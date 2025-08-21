package com.Bank.DTO;

public class AccountersDTO {

	private Long id;
	private String accountHolderName;
	private double amount;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public AccountersDTO(Long id, String accountHolderName, double amount) {
		super();
		this.id = id;
		this.accountHolderName = accountHolderName;
		this.amount = amount;
	}

	public AccountersDTO() {
		super();
	}

}
