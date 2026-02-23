package com.codegnan.exception;

public class InvalidPatientIdException extends RuntimeException{
	public InvalidPatientIdException(String msg) {
		super(msg);
	}

}
