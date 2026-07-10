package com.tejait.batch16.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tejait.batch16.model.LoanApplication;
@Repository

public interface LoansRepository extends JpaRepository<LoanApplication, Integer>{

	boolean existsByMobile(Long mobile);

	boolean existsByMailId(String mailId);

	LoanApplication getByAppId(int id);

	LoanApplication findByAppId(int appid);

	//LoanApplication saveLoanApplication(LoanApplication loanApplication);



}
