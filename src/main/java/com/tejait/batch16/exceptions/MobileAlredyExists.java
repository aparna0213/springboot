package com.tejait.batch16.exceptions;

public class MobileAlredyExists extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public  MobileAlredyExists() {
		super();
	}
	public MobileAlredyExists(String msg) {
		super(msg);
	}

}
