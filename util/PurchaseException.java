package com.wipro.phms.util;

public class PurchaseException extends Exception {
	public String toString() {
		return "Purchase Exception:Purchase failed due to incorrect purchase ID, invalid quantity, duplicate processing attempts, or mismatched customer or medicine details.";
	}
}
