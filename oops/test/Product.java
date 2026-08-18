package com.tnsif.oops.test;

public class Product {
private int productId;
private double price;
// Constructor
public Product(int productId, double price) {
this.productId = productId;
this.price = price;
}
// Getters
public int getProductId() {
return productId;
}
public double getPrice() {
return price;
}
// Method to apply discount
public void applyDiscount(double percentage) {
price = price - (price * (percentage / 100));
}

public static void main(String args[]) {
	Product p=new Product(101, 56.87);
	System.out.println("Product ID: "+p.getProductId()+" Price: "+p.getPrice());
}
}
