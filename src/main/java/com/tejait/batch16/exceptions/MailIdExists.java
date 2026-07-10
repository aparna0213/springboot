package com.tejait.batch16.exceptions;

public class MailIdExists extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public MailIdExists() {
		super();
	}
	public MailIdExists(String msg) {
		super(msg);
	}
}
