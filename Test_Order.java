package com.tka.Jan1;

public class Test_Order {

	public static void main(String[] args) {
		
		    Order o1 = new Order(1, "Prajakta", 1200, "Placed");
		    System.out.println(o1.getOrderId());
	        System.out.println(o1.getCustomerName());
	        System.out.println(o1.getAmount());
	        System.out.println(o1.getStatus());
	        System.out.println("---------------------");
	        
	        Order o2 = new Order(2, "Riya", 2300, "Shipped");
	        System.out.println(o2.getOrderId());
	        System.out.println(o2.getCustomerName());
	        System.out.println(o2.getAmount());
	        System.out.println(o2.getStatus());
	        System.out.println("---------------------");
	        Order o3 = new Order(3, "Neha", 3400, "Delivered");
	        System.out.println(o3.getOrderId());
	        System.out.println(o3.getCustomerName());
	        System.out.println(o3.getAmount());
	        System.out.println(o3.getStatus());
	        System.out.println("---------------------");

	        Order o4 = new Order(4, "Rahul", 1500, "Cancelled");
	        System.out.println(o4.getOrderId());
	        System.out.println(o4.getCustomerName());
	        System.out.println(o4.getAmount());
	        System.out.println(o4.getStatus());
	        System.out.println("---------------------");
	        Order o5 = new Order(5, "Sneha", 2700, "Placed");
	        System.out.println(o5.getOrderId());
	        System.out.println(o5.getCustomerName());
	        System.out.println(o5.getAmount());
	        System.out.println(o5.getStatus());
	        System.out.println("---------------------");
	        Order o6 = new Order(6, "Kunal", 3100, "Shipped");
	        System.out.println(o6.getOrderId());
	        System.out.println(o6.getCustomerName());
	        System.out.println(o6.getAmount());
	        System.out.println(o6.getStatus());
	        System.out.println("---------------------");
	        Order o7 = new Order(7, "Pooja", 1800, "Delivered");
	        System.out.println(o7.getOrderId());
	        System.out.println(o7.getCustomerName());
	        System.out.println(o7.getAmount());
	        System.out.println(o7.getStatus());
	        System.out.println("---------------------");
	        Order o8 = new Order(8, "Saurabh", 2200, "Placed");
	        System.out.println(o8.getOrderId());
	        System.out.println(o8.getCustomerName());
	        System.out.println(o8.getAmount());
	        System.out.println(o8.getStatus());
	        System.out.println("---------------------");

	        Order o9 = new Order(9, "Anita", 2900, "Shipped");
	        System.out.println(o9.getOrderId());
	        System.out.println(o9.getCustomerName());
	        System.out.println(o9.getAmount());
	        System.out.println(o9.getStatus());
	        System.out.println("---------------------");
	        
	        Order o10 = new Order(10, "Vikas", 4000, "Delivered");
	        System.out.println(o10.getOrderId());
	        System.out.println(o10.getCustomerName());
	        System.out.println(o10.getAmount());
	        System.out.println(o10.getStatus());
	        System.out.println("---------------------");
	        
	        
	        o1.setStatus("Delivered"); 
	        o2.setAmount(2500);	   
	        o3.setCustomerName("Neha Sharma");	       
	        o4.setStatus("Cancelled");
	        o5.setAmount(3000);	     
	        o6.setCustomerName("Kunal Patil");
	        o7.setStatus("Shipped");
	        o8.setAmount(2400);	      
	        o9.setCustomerName("Anita Deshmukh");	     
	        o10.setStatus("Delivered");

	        System.out.println(o1.getStatus());
	        System.out.println(o2.getAmount());
	        System.out.println(o3.getCustomerName());
	        System.out.println(o4.getStatus());
	        System.out.println(o5.getAmount());
	        System.out.println(o6.getCustomerName());
	        System.out.println(o7.getStatus());
	        System.out.println(o8.getAmount());
	        System.out.println(o9.getCustomerName());
	        System.out.println(o10.getStatus());
	        System.out.println("--------------***--------------");
	        

	}

}
