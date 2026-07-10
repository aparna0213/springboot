package com.tejait.batch16.service;

import java.util.List;

import com.tejait.batch16.model.BusinessProduct;
import com.tejait.batch16.model.CompanyAddress;
import com.tejait.batch16.model.CompanyDetails;
import com.tejait.batch16.model.LoanApplication;

public interface LoanAppService {

	boolean isMobileExist(Long mobile);

	boolean isMailExist(String mailId);

	LoanApplication saveLoanApplication(LoanApplication loanApplication);

	List<LoanApplication> getAllLoanDetails();

	LoanApplication getByAppId(int id);

	BusinessProduct saveBusinessProductDetails(BusinessProduct product);
	
	BusinessProduct getProductDetails(int appId);

	CompanyDetails saveCompanyDetails(CompanyDetails company);

	CompanyDetails getCompanyDetails(int appId);

	CompanyAddress saveCompanyAddress(CompanyAddress address);

	CompanyAddress getCompanyAddress(int appId);

	

}
