package com.tejait.batch16.controller;
import com.tejait.batch16.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.batch16.model.Payment;

@RestController
@RequestMapping("payment")
public class PaymentController {
	
		final org.apache.logging.log4j.Logger logger=org.apache.logging.log4j.LogManager.getLogger(PaymentController.class);
		@Autowired
		 private PaymentService service;
		@GetMapping("savePayment")
		public ResponseEntity<Payment>makePayment(@RequestBody Payment payment){
			logger.debug("Enterd into payment controller make payment method");
			logger.info("Payment data:{}",payment);
			Payment savedPayment=service.savePayment(payment);
			logger.info("saved payment data:{}",savedPayment);
			
			return new ResponseEntity<Payment>(savedPayment,HttpStatus.OK);
		}
		
		@GetMapping("findById/{paymentId}")
		public ResponseEntity<Payment> findById(@PathVariable int paymentId) {

		    logger.debug("find by id into payment controller");
		    logger.info("payment id: {}", paymentId);

		    Payment payment = service.findById(paymentId);

		    return new ResponseEntity<>(payment, HttpStatus.OK);
		}
}
