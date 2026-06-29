package com.wipro.phms.service;
import java.time.LocalDate;
import java.util.ArrayList;
import com.wipro.phms.entity.*;
import com.wipro.phms.util.InvalidCustomerException;
import com.wipro.phms.util.MedicineNotAvailableException;

public class PharmacyService {
	private ArrayList<Customer> customers;
	private ArrayList<Medicine> medicines;
	private ArrayList<Purchase> purchases;
	public PharmacyService(ArrayList<Customer> customers, ArrayList<Medicine> medicines, ArrayList<Purchase> purchases) {
		this.customers=customers;
		this.medicines=medicines;
		this.purchases=purchases;
	}
public boolean validateCustomer(String customerId) throws InvalidCustomerException{
			for(Customer c:customers) {
				if(c.getId().equals(customerId)) {
					return true;
				}
			}
throw new InvalidCustomerException();
}
public Medicine validateMedicine(String medicineId, int quantityAvailable) throws MedicineNotAvailableException{
	for(Medicine m:medicines) {
		if(m.getMId().equals(medicineId)) {
			if(LocalDate.parse(m.getExpiryDate()).isBefore(LocalDate.now())) {
			    throw new MedicineNotAvailableException();
			}
			if(m.getQuantity()<quantityAvailable) {
				throw new MedicineNotAvailableException(); 
			}
		}
		return m;
	}
	throw new MedicineNotAvailableException();
}
public Purchase createPurchase(String customerId, String medicineId, int qty)throws Exception {
    validateCustomer(customerId);
    Medicine m = validateMedicine(medicineId, qty);
    m.setQuantity(m.getQuantity() - qty);
    double total = m.getPrice() * qty;
    Purchase p = new Purchase(medicineId, medicineId, medicineId, qty, total);
    p.setPId("P" + (purchases.size() + 1));
    p.setCId(customerId);
    p.setMId(medicineId);
    p.setQuantity(qty);
    p.setTotalAmount(total);
    purchases.add(p);
    return p;
}
public void printPurchaseHistory(String customerId) {

    System.out.println("Purchase History");

    for (int i = 0; i < purchases.size(); i++) {

        Purchase p = purchases.get(i);

        if (p.getCId().equals(customerId)) {

            String medicineName = "";

            // Find medicine name using medicineId
            for (int j = 0; j < medicines.size(); j++) {

                Medicine m = medicines.get(j);

                if (m.getMId().equals(p.getMId())) {
                    medicineName = m.getName();
                    break;
                }
            }
            System.out.println("Purchase ID : " + p.getPId());
            System.out.println("Medicine    : " + medicineName);
            System.out.println("Quantity    : " + p.getQuantity());
            System.out.println("Total Amount: " + p.getTotalAmount());
        }
    }
}
}



