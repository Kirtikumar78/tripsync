package com.tripsync.expense.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tripsync.expense.entity.Settlement;

public interface SettlementRepository extends JpaRepository<Settlement, Long>{
	List<Settlement> findByTripIdOrderBySettleAtDesc(Long tripId);
	
    List<Settlement> findByTripIdAndPayerId(Long tripId,Long payerId);
    List<Settlement> findByTripIdAndPayeeId(Long tripId,Long payeeId);
}
