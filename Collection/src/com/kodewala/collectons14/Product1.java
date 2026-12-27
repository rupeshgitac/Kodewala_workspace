package com.kodewala.collectons14;
// Product's objects are not comparable --> that's why we need to implements Comparable<Product1>  and override compareTo() method
public class Product1 implements Comparable<Product1> {

	String productName;
	String productType;

	public Product1(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}

	@Override
	public int compareTo(Product1 p1) {
		
		int result = this.productName.compareTo(p1.productName);
		if(result == 0) {
			
			return this.productType.compareTo(p1.productType);
		}
		return this.productName.compareTo(p1.productName); // -->  comparison using multiple field --> both (productName and productType) for sorting
	}	
}
