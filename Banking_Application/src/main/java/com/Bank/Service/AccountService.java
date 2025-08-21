package com.Bank.Service;

import java.util.List;

import com.Bank.DTO.AccountersDTO;

public interface AccountService {
	
	AccountersDTO createAccount(AccountersDTO accountDto);
	
	AccountersDTO getAccountById(Long id);
	
	AccountersDTO DepositAmount(Long id, double amount);
	
	AccountersDTO withdraw(Long id, double amount);
	
	List<AccountersDTO> getAllAccounts();
	
	void  deleteAccount(Long id);
	
   AccountersDTO transfer(Long fromAccountId,Long toAccountId,double amount);
	
	

}
