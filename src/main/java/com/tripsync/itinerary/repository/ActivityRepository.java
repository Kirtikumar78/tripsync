package com.tripsync.itinerary.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tripsync.itinerary.entity.Activity;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
	 List<Activity> findByItineraryIdOrderByDisplayOrderAsc(Long itineraryId);
//	 Optional<Activity> findByIdAndItineraryId(Long id, Long itineraryId);
	 List<Activity> findByItineraryTripOrderByDisplayOrderAsc(Long tripId);
}
