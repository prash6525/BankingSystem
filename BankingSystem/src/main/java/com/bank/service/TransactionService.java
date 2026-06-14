package com.bank.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Transaction;
import com.bank.repository.TransactionRepository;

@Service
public class TransactionService
{
	  @Autowired
	    private TransactionRepository transactionRepository;

	    public Transaction saveTransaction(Transaction transaction) {
	        return transactionRepository.save(transaction);
	    }

	    public List<Transaction> getAllTransactions() {
	        return transactionRepository.findAll();
	    }
}
