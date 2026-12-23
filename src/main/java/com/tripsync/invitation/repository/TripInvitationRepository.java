package com.tripsync.invitation.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tripsync.invitation.entity.InvitationStatus;
import com.tripsync.invitation.entity.TripInvitation;

public interface TripInvitationRepository extends JpaRepository<TripInvitation, Long> {
	List<TripInvitation>findByInviteeEmailIgnoreCase(String inviteeEmail);
	List<TripInvitation>findByTripId(Long tripId);
	Optional<TripInvitation>findByTripIdAndInviteeEmailIgnoreCase(Long id,String inviteeEmail);
	boolean existsByTripIdAndInviteeEmailIgnoreCaseAndStatus(Long tripId,String inviteeEmail,InvitationStatus invitationStatus);
	 
}
