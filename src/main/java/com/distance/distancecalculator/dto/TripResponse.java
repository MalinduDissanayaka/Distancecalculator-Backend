package com.distance.distancecalculator.dto;

import com.distance.distancecalculator.entity.Trip;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripResponse {

    private Long id;

    private String startLocation;
    private Double startLat;
    private Double startLng;

    private String dropLocation;
    private Double dropLat;
    private Double dropLng;

    private BigDecimal distanceKm;
    private BigDecimal durationMinutes;
    private BigDecimal totalFareLkr;

    /** ISO-8601 UTC timestamp, e.g. 2026-09-27T10:15:30Z */
    private Instant createdAt;

    public static TripResponse from(Trip trip) {
        return TripResponse.builder()
                .id(trip.getId())
                .startLocation(trip.getStartLocationName())
                .startLat(trip.getStartLat())
                .startLng(trip.getStartLng())
                .dropLocation(trip.getDropLocationName())
                .dropLat(trip.getDropLat())
                .dropLng(trip.getDropLng())
                .distanceKm(trip.getDistanceKm())
                .durationMinutes(trip.getDurationMinutes())
                .totalFareLkr(trip.getTotalFareLkr())
                .createdAt(trip.getCreatedAt())
                .build();
    }
}
