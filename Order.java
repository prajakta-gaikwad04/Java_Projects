package com.tka.Jan1;

public class Order {

	    private int orderId;
	    private String customerName;
	    private double amount;
	   private String status;
	   public Order(){
	   }
	public Order(int orderId, String customerName, double amount, String status) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.amount = amount;
		this.status = status;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	   


		
		
			
		}


