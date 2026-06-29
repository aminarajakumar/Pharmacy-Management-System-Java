package com.wipro.phms.util;

public class InvalidCustomerException extends Exception {
	public String toString() {
		return "InvalidCustomerException:Customer ID not found in the registered database.";
		
	}
}
