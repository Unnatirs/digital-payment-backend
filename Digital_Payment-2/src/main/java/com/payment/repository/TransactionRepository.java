package com.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.payment.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{
		long countByStatus(String status);

	    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.status = 'SUCCESS'")
	    Double getTotalTransferredAmount();
}
