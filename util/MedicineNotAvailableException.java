package com.wipro.phms.util;

public class MedicineNotAvailableException extends Exception {
	public String toString() {
		return "MedicineNotAvailableException:Requested medicine is either out of stock, expired, or no longer sold.";
	}
}
