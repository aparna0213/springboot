package com.tejait.batch16.serviceimpl;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejait.batch16.model.BusinessProduct;
import com.tejait.batch16.model.CompanyAddress;
import com.tejait.batch16.model.CompanyDetails;
import com.tejait.batch16.model.LoanApplication;
import com.tejait.batch16.repository.BusinessProductRepository;
import com.tejait.batch16.repository.CompanyAddressRepository;
import com.tejait.batch16.repository.CompanyDetailsRepository;
import com.tejait.batch16.repository.LoansRepository;
import com.tejait.batch16.service.LoanAppService;

import lombok.AllArgsConstructor;

@Service
public class LoanAppServiceImpl implements LoanAppService{
	@Autowired
LoansRepository repository;
	@Autowired
	BusinessProductRepository productRepository;
	@Autowired
	CompanyDetailsRepository detailsRepository;
	@Autowired
	CompanyAddressRepository addressRepository;
	@Override
	public boolean isMobileExist(Long mobile) {
		return repository.existsByMobile(mobile);
	}

	@Override
	public boolean isMailExist(String mailId) {
		return repository.existsByMailId(mailId);
	}

	@Override
	public LoanApplication saveLoanApplication(LoanApplication loanApplication) {
		return repository.save(loanApplication) ;
	}

	@Override
	public List<LoanApplication> getAllLoanDetails() {
		return repository.findAll();
	}

	@Override
	public LoanApplication getByAppId(int id) {
		return repository.getByAppId(id);
	}

	@Override
	public BusinessProduct saveBusinessProductDetails(BusinessProduct product) {
		
		BusinessProduct businessProduct=productRepository.findByAppId(product.getAppId());
		boolean result=false;
		if(businessProduct!=null) {
			result=productRepository.existsByAppId(product.getAppId());
			System.out.println("result is.."+result);
		}
		if(result) {
			businessProduct.setAppId(product.getAppId());
			businessProduct.setLoanAmount(product.getLoanAmount());
			businessProduct.setNatureOfBusiness(product.getNatureOfBusiness());
			businessProduct.setPurposeOfLoan(product.getPurposeOfLoan());
			businessProduct.setTenure(product.getTenure());
			return productRepository.save(businessProduct);
		}else {
			return productRepository.save(product);
		}
		//	
		}
	@Override
	public BusinessProduct getProductDetails(int appId) {
		return productRepository.findByappId(appId);
		//return productRepository.findById(appId).get();

	}

	@Override
	public CompanyDetails saveCompanyDetails(CompanyDetails company) {
		CompanyDetails companyDetails=detailsRepository.findByAppId(company.getAppId());
		boolean result=false;
		if(companyDetails!=null) {
			companyDetails.setAppId(company.getAppId());
			companyDetails.setCompanyName(company.getCompanyName());
			companyDetails.setDateOfEstablish(company.getDateOfEstablish());
			companyDetails.setGstin(company.getGstin());
			companyDetails.setCompanyPan(company.getCompanyPan());
			companyDetails.setIndustryType(company.getIndustryType());
			companyDetails.setTurnover(company.getTurnover());
			return detailsRepository.save(companyDetails);
		}else {
			return detailsRepository.save(company);
		}
		
	}

	@Override
	public CompanyDetails getCompanyDetails(int appId) {
		return detailsRepository.findByAppId(appId);
	}

	@Override
	public CompanyAddress saveCompanyAddress(CompanyAddress address) {
		CompanyAddress companyAddress=addressRepository.findByAppId(address.getAppId());
		boolean result=false;
		if(companyAddress!=null) {
			companyAddress.setAppId(address.getAppId());
			companyAddress.setFlatnum(address.getFlatnum());
			companyAddress.setBuilding(address.getBuilding());
			companyAddress.setLine(address.getLine());
			companyAddress.setState(address.getState());
			companyAddress.setCity(address.getCity());
			companyAddress.setPincode(address.getPincode());
			companyAddress.setLandmark(address.getLandmark());
			companyAddress.setArea(address.getArea());
			return addressRepository.save(companyAddress);
		}else {
			return addressRepository.save(address);
		}
	}

	@Override
	public CompanyAddress getCompanyAddress(int appId) {
		return addressRepository.findByAppId(appId);
	}

}







