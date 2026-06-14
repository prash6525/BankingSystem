package com.bank.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.entity.Transaction;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private TransactionRepository transactionRepository;

    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Account not found"));
    }

    public Account updateAccount(Long id, Account account) {

        Account existing = getAccountById(id);

        existing.setAccountType(account.getAccountType());
        existing.setBalance(account.getBalance());

        return accountRepository.save(existing);
    }

    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }
    
    public Account deposit(Long accountNumber, int amount) {

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));

        account.setBalance(account.getBalance() + amount);

        accountRepository.save(account);

        Transaction transaction = new Transaction();

        transaction.setTransactionType("DEPOSIT");
        transaction.setToAccount(accountNumber);
        transaction.setAmount(amount);
        transaction.setTransactionDate(LocalDateTime.now());

        transactionRepository.save(transaction);

        return account;
    }
    
    public Account withdraw(Long accountNumber, int amount) {

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                    new RuntimeException("Account not found"));

        if(amount <= 0) {
            throw new RuntimeException("Invalid amount");
        }

        if(account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);

        account.setBalance(account.getBalance() - amount);

        accountRepository.save(account);

        Transaction transaction = new Transaction();

        transaction.setTransactionType("WITHDRAW");
        transaction.setFromAccount(accountNumber);
        transaction.setAmount(amount);
        transaction.setTransactionDate(LocalDateTime.now());

        transactionRepository.save(transaction);

        return account;
    }
    
    public String transfer(Long fromAccount,
            Long toAccount,
            int amount) {

Account source = accountRepository
 .findByAccountNumber(fromAccount)
 .orElseThrow(() ->
     new RuntimeException("Source account not found"));

Account destination = accountRepository
 .findByAccountNumber(toAccount)
 .orElseThrow(() ->
     new RuntimeException("Destination account not found"));

if (amount <= 0) {
throw new RuntimeException("Invalid amount");
}

if (source.getBalance() < amount) {
throw new RuntimeException("Insufficient balance");
}

source.setBalance(source.getBalance() - amount);
destination.setBalance(destination.getBalance() + amount);

accountRepository.save(source);
accountRepository.save(destination);
Transaction transaction = new Transaction();

transaction.setTransactionType("TRANSFER");
transaction.setFromAccount(fromAccount);
transaction.setToAccount(toAccount);
transaction.setAmount(amount);
transaction.setTransactionDate(LocalDateTime.now());

transactionRepository.save(transaction); 

return "Transfer Successful";
}
    
    
}
