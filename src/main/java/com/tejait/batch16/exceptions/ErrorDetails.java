package com.tejait.batch16.exceptions;

import java.util.Date;

public class ErrorDetails {
	Date timestamp;
	int status;
	String error;
	String msg;
	String path;
	public ErrorDetails(Date timestamp, int status, String error, String msg, String path) {
		super();
		this.timestamp = timestamp;
		this.status = status;
		this.error = error;
		this.msg = msg;
		this.path = path;
	}
	public Date getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(Date timestamp) {
		this.timestamp = timestamp;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}

	
	

}
