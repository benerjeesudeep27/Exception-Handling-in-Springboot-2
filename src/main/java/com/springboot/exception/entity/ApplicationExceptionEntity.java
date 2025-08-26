package com.springboot.exception.entity;

import java.time.LocalDateTime;

public class ApplicationExceptionEntity {
	private String expCode;
	private String expMessage;
	private LocalDateTime expDateTime;
	public String getExpCode() {
		return expCode;
	}
	public void setExpCode(String expCode) {
		this.expCode = expCode;
	}
	public String getExpMessage() {
		return expMessage;
	}
	public void setExpMessage(String expMessage) {
		this.expMessage = expMessage;
	}
	public LocalDateTime getExpDateTime() {
		return expDateTime;
	}
	public void setExpDateTime(LocalDateTime expDateTime) {
		this.expDateTime = expDateTime;
	}
}
