package com.distance.distancecalculator.service;

import com.distance.distancecalculator.dto.TripRequest;
import com.distance.distancecalculator.dto.TripResponse;
import com.distance.distancecalculator.entity.Trip;
import com.distance.distancecalculator.entity.User;
import com.distance.distancecalculator.exception.ResourceNotFoundException;
import com.distance.distancecalculator.repository.TripRepository;
import com.distance.distancecalculator.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TripService {

    private static final BigDecimal SECONDS_PER_MINUTE = BigDecimal.valueOf(60);

    private final TripRepository tripRepository;
    private final UserRepository userRepository;

    /**
     * Saves a calculated trip to the history of the given user.
     *
     * @param email the authenticated user's email (from the JWT)
     */
    @Transactional
    public TripResponse saveTrip(String email, TripRequest request) {
        User user = findUser(email);

        Trip trip = Trip.builder()
                .user(user)
                .startLocationName(request.getStartLocation().trim())
                .startLat(request.getStartLat())
                .startLng(request.getStartLng())
                .dropLocationName(request.getDropLocation().trim())
                .dropLat(request.getDropLat())
                .dropLng(request.getDropLng())
                .distanceKm(request.getDistanceKm().setScale(3, RoundingMode.HALF_UP))
                .durationMinutes(BigDecimal.valueOf(request.getDurationSec())
                        .divide(SECONDS_PER_MINUTE, 2, RoundingMode.HALF_UP))
                .totalFareLkr(request.getFare().setScale(2, RoundingMode.HALF_UP))
                .build();

        // saveAndFlush so createdAt is populated in the response
        return TripResponse.from(tripRepository.saveAndFlush(trip));
    }

    /** All trips for the given user, newest first. */
    @Transactional(readOnly = true)
    public List<TripResponse> getTripHistory(String email) {
        User user = findUser(email);
        return tripRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(TripResponse::from)
                .toList();
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
