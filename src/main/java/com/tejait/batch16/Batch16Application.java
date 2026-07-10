package com.tejait.batch16;

import java.util.logging.LogManager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;

//import ch.qos.logback.classic.Logger;
@EnableFeignClients
@SpringBootApplication
public class Batch16Application {
//private static final org.apache.logging.log4j.Logger logger=org.apache.logging.log4j.LogManager.getLogger(Batch16Application.class);
	private static final org.apache.logging.log4j.Logger logger=org.apache.logging.log4j.LogManager.getLogger(Batch16Application.class);
	//private static final Logger logger=LogManager.getLogger(Batch16Application.class)
	public static void main(String[] args) {
		SpringApplication.run(Batch16Application.class, args);
		logger.debug("debug method");//for developer use case
		logger.info("info method");//production use case
		logger.warn("warn method");//to show warning logs
		logger.error("error method");//to show error logs
		logger.fatal("fatal method");//to show server or database(db) issues logs
	}

}
