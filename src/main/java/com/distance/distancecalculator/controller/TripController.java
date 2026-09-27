package com.distance.distancecalculator.controller;

import com.distance.distancecalculator.dto.TripRequest;
import com.distance.distancecalculator.dto.TripResponse;
import com.distance.distancecalculator.service.TripService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Trip endpoints. All require "Authorization: Bearer <token>".
 * The user is always taken from the token, never from the request body,
 * so users can only read and write their own trips.
 */
@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;

    @PostMapping("/calculate-and-save")
    public ResponseEntity<TripResponse> calculateAndSave(@AuthenticationPrincipal UserDetails principal,
                                                         @Valid @RequestBody TripRequest request) {
        TripResponse saved = tripService.saveTrip(principal.getUsername(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/history")
    public ResponseEntity<List<TripResponse>> history(@AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.ok(tripService.getTripHistory(principal.getUsername()));
    }
}
