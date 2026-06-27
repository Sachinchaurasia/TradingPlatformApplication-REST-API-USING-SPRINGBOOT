package com.example.trading.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

public class TraderAddBalanceDTO {

	@Email
	private String email;
	
	@NotNull
	private Double amount;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
	
	
}
