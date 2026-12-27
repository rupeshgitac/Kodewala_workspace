package com.kodewala.collectons14;
// Driver  and Product
// Product's objects are not comparable --> that's why we need to implements Comparable<Product>  and override compareTo() method
public class Product implements Comparable<Product> {

	String productName;
	String productType;

	public Product(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}

	@Override
	public int compareTo(Product p) {
		
		//return this.productName.compareTo(p.productName) + this.productType.compareTo(p.productType);
		System.out.println("comparing(new) : " +this.productName +", against(existing) : " +p.productName);
		System.out.println("result is : "+this.productName.compareTo(p.productName));
		return this.productName.compareTo(p.productName); // --> As of now we want to sorting based on (productName) only not the both (productName and productType) --> comparison based on both(productName and productType)--> see class product1 and Driver1
	}	
}
