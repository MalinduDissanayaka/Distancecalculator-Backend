package com.distance.distancecalculator.repository;

import com.distance.distancecalculator.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

    /** Trip history for a user, newest first. */
    List<Trip> findByUserIdOrderByCreatedAtDesc(Long userId);
}
