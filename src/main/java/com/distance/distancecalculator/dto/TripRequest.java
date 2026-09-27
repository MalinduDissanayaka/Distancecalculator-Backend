package com.distance.distancecalculator.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Payload sent by the app after it has calculated a route and fare.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TripRequest {

    @NotBlank(message = "startLocation is required")
    @Size(max = 500)
    private String startLocation;

    @NotBlank(message = "dropLocation is required")
    @Size(max = 500)
    private String dropLocation;

    @NotNull(message = "startLat is required")
    @DecimalMin(value = "-90.0") @DecimalMax(value = "90.0")
    private Double startLat;

    @NotNull(message = "startLng is required")
    @DecimalMin(value = "-180.0") @DecimalMax(value = "180.0")
    private Double startLng;

    @NotNull(message = "dropLat is required")
    @DecimalMin(value = "-90.0") @DecimalMax(value = "90.0")
    private Double dropLat;

    @NotNull(message = "dropLng is required")
    @DecimalMin(value = "-180.0") @DecimalMax(value = "180.0")
    private Double dropLng;

    @NotNull(message = "distanceKm is required")
    @PositiveOrZero(message = "distanceKm cannot be negative")
    private BigDecimal distanceKm;

    /** Route duration in seconds (as returned by most routing APIs). Stored as minutes. */
    @NotNull(message = "durationSec is required")
    @PositiveOrZero(message = "durationSec cannot be negative")
    private Long durationSec;

    /** Total fare in LKR. */
    @NotNull(message = "fare is required")
    @PositiveOrZero(message = "fare cannot be negative")
    private BigDecimal fare;
}
