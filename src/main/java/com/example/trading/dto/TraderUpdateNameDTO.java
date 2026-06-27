package com.example.trading.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

public class TraderUpdateNameDTO {

	@NotBlank
	private String name;
	
	@Email
	@NotBlank
	private String email;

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
	
	
	
	
}
