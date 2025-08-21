package com.Bank.Repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Bank.Entity.UserTransactions;

public interface UserTransactionsRepository extends JpaRepository<UserTransactions,Long>{
	
	

}
