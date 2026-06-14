package com.bank.dto;

public class WithdrawRequest {
	 private Long accountNumber;
	    private int amount;

	    public Long getAccountNumber() {
	        return accountNumber;
	    }

	    public void setAccountNumber(Long accountNumber) {
	        this.accountNumber = accountNumber;
	    }

	    public int getAmount() {
	        return amount;
	    }

	    public void setAmount(int amount) {
	        this.amount = amount;
	    }

}
