package com.Bank.Controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.DTO.AccountersDTO;
import com.Bank.Service.AccountService;

@RestController
@RequestMapping("/bank/account")
public class AccountController {

	private AccountService accountservice;

	public AccountController(AccountService accountservice) {
		this.accountservice = accountservice;
	}

	@PostMapping("/create")
	public ResponseEntity<AccountersDTO> addAccount(@RequestBody AccountersDTO accountersDTO) {
		return new ResponseEntity<>(accountservice.createAccount(accountersDTO), HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<AccountersDTO> getAccountById(@PathVariable long id) {
		AccountersDTO accountersDTO = accountservice.getAccountById(id);
		return ResponseEntity.ok(accountersDTO);
	}

	@PutMapping("/{id}/deposit")
	public ResponseEntity<AccountersDTO> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request) {
		Double amount = request.get("amount");
		AccountersDTO accountersDTO = accountservice.DepositAmount(id, amount);
		return ResponseEntity.ok(accountersDTO);

	}

	@PutMapping("/{id}/withdraw")
	public AccountersDTO withdraw(@PathVariable Long id, @RequestBody Map<String, Double> request) {
		Double amount = request.get("amount");
		AccountersDTO accountersDTO = accountservice.withdraw(id, amount);
		return accountersDTO;

	}

	@GetMapping("/all")
	public ResponseEntity<List<AccountersDTO>> getAllAccounts() {
		List<AccountersDTO> accounts = accountservice.getAllAccounts();
		return ResponseEntity.ok(accounts);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long id) {
		accountservice.deleteAccount(id);
		return ResponseEntity.ok("Account deleted Successfully");
	}

	@PutMapping("/{fromId}/transfer/{toId}")
	public ResponseEntity<AccountersDTO> transferamount(@PathVariable Long fromId, @PathVariable Long toId,
			@RequestBody Map<String, Double> request) {
		Double amount = request.get("amount");
		AccountersDTO updatedAccount = accountservice.transfer(fromId, toId, amount);
		return ResponseEntity.ok(updatedAccount);
	}

}
