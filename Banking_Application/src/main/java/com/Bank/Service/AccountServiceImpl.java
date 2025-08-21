package com.Bank.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Bank.DTO.AccountersDTO;
import com.Bank.Entity.Account;
import com.Bank.Mapper.AccountMapper;
import com.Bank.Repositorys.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

	private AccountRepository accountrepository;

	public AccountServiceImpl(AccountRepository accountrepository) {
		this.accountrepository = accountrepository;
	}

	@Override
	public AccountersDTO createAccount(AccountersDTO accountDto) {
		Account account = AccountMapper.maptoAccount(accountDto);
		Account saveAccount = accountrepository.save(account);
		return AccountMapper.maptoAccountersDTO(saveAccount);

	}

	@Override
	public AccountersDTO getAccountById(Long id) {
		Account account = accountrepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account Does not exits"));

		return AccountMapper.maptoAccountersDTO(account);
	}

	@Override
	public AccountersDTO DepositAmount(Long id, double amount) {
		Account account = accountrepository.findById(id).orElseThrow(() -> new RuntimeException("Acount not Found"));
		double total = account.getAmount() + amount;
		account.setAmount(total);
		Account save = accountrepository.save(account);

		return AccountMapper.maptoAccountersDTO(save);
	}

	@Override
	public AccountersDTO withdraw(Long id, double amount) {
		Account account = accountrepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
		if (account.getAmount() < amount) {
			throw new RuntimeException("Insufficient balance");
		}

		double total = account.getAmount() - amount;
		account.setAmount(total);
		Account save = accountrepository.save(account);
		return AccountMapper.maptoAccountersDTO(save);
	}

	@Override
	public List<AccountersDTO> getAllAccounts() {
		List<Account> accounts = accountrepository.findAll();
		return accounts.stream().map((account) -> AccountMapper.maptoAccountersDTO(account))
				.collect(Collectors.toList());
	}

	@Override
	public void deleteAccount(Long id) {
		accountrepository.deleteById(id);
	}

	@Override
	public AccountersDTO transfer(Long fromAccountId, Long toAccountId, double amount) {
		Account fromAccount = accountrepository.findById(fromAccountId)
				.orElseThrow(() -> new RuntimeException("sender account not found"));
		Account toAccount = accountrepository.findById(toAccountId)
				.orElseThrow(() -> new RuntimeException("Receiver Account not Found"));
		if (fromAccount.getAmount() < amount) {
			throw new RuntimeException("Insufficient funds");

		}
		fromAccount.setAmount(fromAccount.getAmount() - amount);
		toAccount.setAmount(toAccount.getAmount() + amount);

		accountrepository.save(fromAccount);
		accountrepository.save(toAccount);
		return AccountMapper.maptoAccountersDTO(fromAccount);
	}

}
