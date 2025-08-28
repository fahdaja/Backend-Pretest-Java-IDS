package com.Transaction.Api.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Transaction.Api.Repository.TransactionRepository;
import com.Transaction.Api.Entity.Transaction; // Add this import if Transaction is in the Model package


@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
