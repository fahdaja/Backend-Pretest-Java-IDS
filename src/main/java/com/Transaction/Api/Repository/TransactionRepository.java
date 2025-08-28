package com.Transaction.Api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.Transaction.Api.Entity.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {}
