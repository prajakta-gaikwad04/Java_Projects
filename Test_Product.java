package com.tka.Jan1;

public class Test_Product {


	    public static void main(String[] args) {

	        Product pr1 = new Product(101, "Laptop", 55000, "Electronics");
	        System.out.println(pr1.getPid());
	        System.out.println(pr1.getPname());
	        System.out.println(pr1.getPrice());
	        System.out.println(pr1.getCategory());
	        System.out.println("Oops! Price is incorrect...");
	        pr1.setPrice(60000);
	        System.out.println("Updated Price : "+ (pr1.getPrice()));
	        System.out.println("--------------------------");

	        Product pr2 = new Product(102, "Mobile", 25000, "Electronics");
	        System.out.println(pr2.getPid());
	        System.out.println(pr2.getPname());
	        System.out.println(pr2.getPrice());
	        System.out.println(pr2.getCategory());
	        System.out.println("--------------------------");

	        Product pr3 = new Product(103, "Shoes", 3000, "Fashion");
	        System.out.println(pr3.getPid());
	        System.out.println(pr3.getPname());
	        System.out.println(pr3.getPrice());
	        System.out.println(pr3.getCategory());
	        System.out.println("--------------------------");
	        
	        Product pr4 = new Product(104, "Tablet", 20000, "Electronics");
	        System.out.println(pr4.getPid());
	        System.out.println(pr4.getPname());
	        System.out.println(pr4.getPrice());
	        System.out.println(pr4.getCategory());
	        System.out.println("--------------------------");

	        Product pr5 = new Product(105, "Watch", 5000, "Fashion");
	        System.out.println(pr5.getPid());
	        System.out.println(pr5.getPname());
	        System.out.println(pr5.getPrice());
	        System.out.println(pr5.getCategory());
	        System.out.println("--------------------------");

	        Product pr6 = new Product(106, "Headphones", 3000, "Electronics");
	        System.out.println(pr6.getPid());
	        System.out.println(pr6.getPname());
	        System.out.println(pr6.getPrice());
	        System.out.println(pr6.getCategory());
	        System.out.println("--------------------------");

	        Product pr7 = new Product(107, "Backpack", 2000, "Fashion");
	        System.out.println(pr7.getPid());
	        System.out.println(pr7.getPname());
	        System.out.println(pr7.getPrice());
	        System.out.println(pr7.getCategory());
	        System.out.println("--------------------------");

	        Product pr8 = new Product(108, "Camera", 35000, "Electronics");
	        System.out.println(pr8.getPid());
	        System.out.println(pr8.getPname());
	        System.out.println(pr8.getPrice());
	        System.out.println(pr8.getCategory());
	        System.out.println("--------------------------");

	        
	        Product pr9 = new Product(109, "Sunglasses", 1500, "Fashion");
	        pr9.setPrice(1800); 
	        System.out.println(pr9.getPid());
	        System.out.println(pr9.getPname());
	        System.out.println(pr9.getPrice());
	        System.out.println(pr9.getCategory());
	        System.out.println("--------------------------");

	        Product pr10 = new Product(110, "Printer", 12000, "Electronics");
	        
	        System.out.println(pr10.getPid());
	        System.out.println(pr10.getPname());
	        pr10.setPname("Laser Printer");
	        System.out.println("Updated Name :"+(pr10.getPname()));	        
	        System.out.println(pr10.getPrice());
	        System.out.println(pr10.getCategory());
	        
	        System.out.println("--------------------------");
	   
	    }
	}

	



