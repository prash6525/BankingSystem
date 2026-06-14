package com.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Transaction;
import com.bank.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController 
{
	   @Autowired
	    private TransactionService transactionService;

	    @GetMapping
	    public List<Transaction> getAllTransactions() {
	        return transactionService.getAllTransactions();
	    }
}
