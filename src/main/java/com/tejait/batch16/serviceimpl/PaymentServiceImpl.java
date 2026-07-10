package com.tejait.batch16.serviceimpl;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tejait.batch16.service.PaymentService;
import com.tejait.batch16.controller.PaymentController;
import com.tejait.batch16.model.Payment;
import com.tejait.batch16.repository.PaymentRepository;
@Service
public class PaymentServiceImpl implements PaymentService {
	final org.apache.logging.log4j.Logger logger=org.apache.logging.log4j.LogManager.getLogger(PaymentController.class);
@Autowired
PaymentRepository repository;

	@Override
	public Payment savePayment(Payment payment) {
		logger.debug("entered into payment service save payment method");
		logger.info("payment data:{}",payment);
		if(payment.getAmount()<=0) {
			logger.warn("negative amount detected is:{}",payment.getAmount());
			payment.setTransactionId(UUID.randomUUID().toString());
			
		   payment.setTransactionId("Failed");
		   logger.error("NAGATIVE AMOUNT DEtectes is :{}",payment.getAmount());
		  return repository.save(payment);
			
		}
		if(payment.getAmount()>100000) {
			logger.error("error in saving payment data:{}",payment.getAmount());
		}
		try{
			payment.setTransactionId(UUID.randomUUID().toString());
			payment.setStatus("success");
			return repository.save(payment);
		}catch(Exception e){
			logger.error("error in saving data:{}",payment);
			payment.setStatus("failed");
			return repository.save(payment);
		}
		}

	

	@Override
	public Payment findById(int paymentId) {
        logger.debug("entered into payment service findById method");
	    logger.info("paymentId: {}", paymentId);
        Payment payment = repository.findById(paymentId).orElse(null);
        if (payment != null) {
	        logger.info("payment found: {}", payment);
	    } else {
	        logger.warn("payment not found for id: {}", paymentId);
	    }
       return payment;
	}
}
