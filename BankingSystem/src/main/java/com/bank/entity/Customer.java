package com.bank.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Customer {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long customerId;
	private String name;
	private String email;
	@OneToMany(mappedBy = "customer")
	@com.fasterxml.jackson.annotation.JsonIgnore
	private List<Account> accounts;
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	private String mobile;
	public List<Account> getAccounts() {
	    return accounts;
	}

	public void setAccounts(List<Account> accounts) {
	    this.accounts = accounts;
	}
	

}
