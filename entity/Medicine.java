package com.wipro.phms.entity;

public class Medicine {
	private String medicineId;
	private String name;
	private double price;
	private int quantityAvailable;
	private String expiryDate;
	private boolean prescriptionRequired;
	public Medicine(String medicineId,String name,double price,int quantityAvailable,String expiryDate,boolean prescriptionRequired) {
		this.medicineId=medicineId;
		this.name=name;
		this.price=price;
		this.quantityAvailable=quantityAvailable;
		this.expiryDate=expiryDate;
		this.prescriptionRequired=prescriptionRequired;
	}
	
	public String getMId() {
		return medicineId;
	}
	public void setMId(String medicineId) {
		this.medicineId=medicineId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price=price;
	}
	public int getQuantity() {
		return quantityAvailable;
	}
	public void setQuantity(int quantityAvailable) {
		this.quantityAvailable=quantityAvailable;
	}
	public String getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(String expiryDate) {
		this.expiryDate=expiryDate;
	}
	public boolean getPrecription() {
		return prescriptionRequired;
	}
	public void setPrecription(boolean prescriptionRequired) {
		this.prescriptionRequired=prescriptionRequired;
	}
	
}
