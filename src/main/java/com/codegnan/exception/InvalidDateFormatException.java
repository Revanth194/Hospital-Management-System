package com.codegnan.exception;

public class InvalidDateFormatException extends RuntimeException{

	public InvalidDateFormatException(Throwable cause) {
		super("Invalid date format  exception format: dd-mm-yyyy");
		
	}
}
