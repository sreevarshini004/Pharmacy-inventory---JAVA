// IMPORTANT: Change this line to match the package in your Application.java file!
package com.pharmacy.tracker; 

public class Medicine {
    private String name;
    private int stock;
    private String expiry;

    public Medicine(String name, int stock, String expiry) {
        this.name = name;
        this.stock = stock;
        this.expiry = expiry;
    }

    public String getName() { return name; }
    public int getStock() { return stock; }
    public String getExpiry() { return expiry; }
}