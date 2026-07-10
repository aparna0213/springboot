package com.tejait.batch16.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.tejait.batch16.exceptions.MailIdExists;
import com.tejait.batch16.exceptions.MobileAlredyExists;
import com.tejait.batch16.model.BusinessProduct;
import com.tejait.batch16.model.CompanyAddress;
import com.tejait.batch16.model.CompanyDetails;
import com.tejait.batch16.model.LoanApplication;
import com.tejait.batch16.service.LoanAppService;
@CrossOrigin
@RestController
@RequestMapping("loans")
public class LoanController {
	@Autowired
	LoanAppService service;
	@PostMapping("applyLoans")
	public ResponseEntity<LoanApplication>applyloan(@RequestBody LoanApplication loanApplication)   {
		boolean mobileExist=service.isMobileExist(loanApplication .getMobile());
		boolean mailExist=service.isMailExist(loanApplication.getMailId());
		if(mobileExist) {
			//throw new MobileAlredyExists("Mobile is Already Exist");
			throw new MobileAlredyExists("Mobile is Already Exist");
		}
		if(mailExist) {
			throw new MailIdExists("MailId is Already Exist");
		
		}
		LoanApplication loanAppDtls=service.saveLoanApplication(loanApplication);
		return new ResponseEntity<LoanApplication>(loanAppDtls,HttpStatus.CREATED);
		
	}
	@GetMapping("loanTaskboard")
	public ResponseEntity<List<LoanApplication>>getAllLoanDetails(){
		List<LoanApplication> list=service.getAllLoanDetails();
		return new ResponseEntity<>(list,HttpStatus.OK);
		
	}
	@GetMapping("getById/{id}")
	public ResponseEntity<LoanApplication>getByAppId(@PathVariable int id){
		LoanApplication loanApplication=service.getByAppId(id);
		return new  ResponseEntity<LoanApplication>(loanApplication,HttpStatus.OK);
		
	}
	@PostMapping("saveProductDetails/{appId}")
	public ResponseEntity<BusinessProduct>saveBusinessProductDetails(@PathVariable int appId,@RequestBody BusinessProduct product){
		product.setAppId(appId);
		BusinessProduct productDetails=service.saveBusinessProductDetails(product);
		return new ResponseEntity<>(productDetails,HttpStatus.OK) ;
		
	}
	@GetMapping("getProductDetails/{appId}")
	public ResponseEntity<BusinessProduct>getBusinessProductDetails(@PathVariable int appId){
		BusinessProduct product=service.getProductDetails(appId);
		return new ResponseEntity<>(product,HttpStatus.OK);
	}
	@PostMapping("saveCompanyDetails/{appId}")
	public ResponseEntity<CompanyDetails>saveCompanyDetails(@PathVariable int appId,@RequestBody CompanyDetails company){
		company.setAppId(appId);
		CompanyDetails companyDetails=service.saveCompanyDetails(company);
		return new ResponseEntity<>(companyDetails,HttpStatus.OK);
		
	}
	@GetMapping("getCompanyDetails/{appId}")
	public ResponseEntity<CompanyDetails>getCompanyDetails(@PathVariable int appId){
		CompanyDetails companyDetails=service.getCompanyDetails(appId);
		return new ResponseEntity<>(companyDetails,HttpStatus.OK);
	}
	@PostMapping("saveCompanyAddress/{appId}")
	public ResponseEntity<CompanyAddress>getCompanhyAddress(@PathVariable int appId,@RequestBody CompanyAddress address){
		address.setAppId(appId);
		CompanyAddress companyAddress=service.saveCompanyAddress(address);
		return new ResponseEntity<>(companyAddress,HttpStatus.OK);
		
	}
	@GetMapping("getCompanyAddress/{appId}")
	public ResponseEntity<CompanyAddress>getCompanyAddress(@PathVariable int appId){
		CompanyAddress companyAddress=service.getCompanyAddress(appId);
		return new ResponseEntity<CompanyAddress>(companyAddress,HttpStatus.OK);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
