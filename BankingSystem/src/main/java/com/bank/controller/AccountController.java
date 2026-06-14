package com.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bank.dto.DepositRequest;
import com.bank.dto.TransferRequest;
import com.bank.dto.WithdrawRequest;
import com.bank.entity.Account;
import com.bank.service.AccountService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/accounts")
public class AccountController {

	@Autowired
	private AccountService accountService;
	
	@PostMapping
	public Account createAccount(@RequestBody Account account) {
		return accountService.createAccount(account);
	}
	
	@GetMapping
	public List<Account> getaAllAccounts()
	{
		return accountService.getAllAccounts();
	}
	
	@GetMapping("/{id}")
	public Account getAccountById(@PathVariable Long id) {
	    return accountService.getAccountById(id);
	}

	@PutMapping("/{id}")
	public Account updateAccount(@PathVariable Long id,
	                             @RequestBody Account account) {
	    return accountService.updateAccount(id, account);
	}

	@DeleteMapping("/{id}")
	public String deleteAccount(@PathVariable Long id) {
	    accountService.deleteAccount(id);
	    return "Account Deleted";
	}
	
	@PostMapping("/deposit")
	public Account deposit(@RequestBody DepositRequest request) {

	    return accountService.deposit(
	            request.getAccountNumber(),
	            request.getAmount());
	}
	
	@PostMapping("/withdraw")
	public Account withdraw(@RequestBody WithdrawRequest request) {

	    return accountService.withdraw(
	            request.getAccountNumber(),
	            request.getAmount());
	}
	
	@PostMapping("/transfer")
	public String transfer(
	        @RequestBody TransferRequest request) {

	    return accountService.transfer(
	            request.getFromAccount(),
	            request.getToAccount(),
	            request.getAmount());
	}
	
}
