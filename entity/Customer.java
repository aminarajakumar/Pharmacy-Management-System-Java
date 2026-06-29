package com.wipro.phms.entity;

public class Customer {
	private String customerId;
	private String customerName;
	private String contactNumber;
	public Customer(String customerId, String customerName, String contactNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.contactNumber = contactNumber;
    }
	public String getId() {
		return customerId;
	}
	public void setId(String customerId) {
		this.customerId=customerId;
	}
	public String getCName() {
		return customerName;
	}
	public void setCName(String customerName) {
		this.customerName=customerName;
	}
	public String getNumber() {
		return contactNumber;
	}
	public void setNumber(String contactNumber) {
		this.contactNumber=contactNumber;
	}
	
	
	
}
