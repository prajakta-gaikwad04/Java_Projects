package com.tka.Jan1;

public class Product {
	private int pid;
    private String pname;
    private double price;
    private String category;


    public Product() {
    }

   
    public Product(int id, String name, double pr, String cat) {
        pid = id;
        pname = name;
        price = pr;
        category = cat;
    }


    public int getPid() {
        return pid;
    }

    public void setPid(int id) {
        pid = id;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String name) {
        pname = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double pr) {
        price = pr;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String cat) {
        category = cat;
    }
}

