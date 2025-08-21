package com.Bank.Mapper;

import com.Bank.DTO.AccountersDTO;
import com.Bank.Entity.Account;

public class AccountMapper {

	public static Account maptoAccount(AccountersDTO accountDto) {
		Account account = new Account(accountDto.getId(), accountDto.getAccountHolderName(), accountDto.getAmount());
		return account;
	}

	public static AccountersDTO maptoAccountersDTO(Account account) {
		AccountersDTO accountDto = new AccountersDTO(account.getId(), account.getAccountHolderName(),
				account.getAmount());
		return accountDto;
	}
}