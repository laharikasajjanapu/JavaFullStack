package com.oops;

import java.util.Scanner;

public abstract class Order {

	private int orderId;
	private String customerName;
	private int quantity;
	
	
	public Order(int orderId, String customerName, int quantity) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.quantity = quantity;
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
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public void placeOrder() {
		System.out.println("Order is placed ");
		
	}

	public void calculateBill() {
		System.out.println("Total Bill : " + (getQuantity()*100));
		
	}

	public void displayDetails() {
		System.out.println("--------- Orders----");
		
	}
	

}

class PizzaOrders extends Order implements FoodOrders{

	static Scanner sc=new Scanner(System.in);
	public PizzaOrders(int orderId, String customerName, int quantity) {
		super(orderId, customerName, quantity);
	}

	@Override
	public void placeOrder() {
		System.out.println("Order is placed for Pizza");
		
	}

	@Override
	public void calculateBill() {
		System.out.println("Total Bill : " + (getQuantity()*100));
		
	}

	@Override
	public void displayDetails() {
		System.out.println("---------Pizza Orders----");
		System.out.println("Order Id :" + getOrderId());
		System.out.println("Customer Name : " + getCustomerName());
		System.out.println("Quantity   :" + getQuantity());
		placeOrder();
		calculateBill();
		
	}
	
}

class BurgerOrders extends Order implements FoodOrders{

	public BurgerOrders(int orderId, String customerName, int quantity) {
		super(orderId, customerName, quantity);
	}

	@Override
	public void placeOrder() {
		System.out.println("Order is placed for Burger");
		
	}

	@Override
	public void calculateBill() {
		System.out.println("Total Bill : " + (getQuantity()*150));
	}

	@Override
	public void displayDetails() {
		System.out.println("----Burger Orders----");
		System.out.println("Order Id :" + getOrderId());
		System.out.println("Customer Name : " + getCustomerName());
		System.out.println("Quantity   :" + getQuantity());
		placeOrder();
		calculateBill();
	}
	
}

class BiryaniOrders extends Order implements FoodOrders{

	public BiryaniOrders(int orderId, String customerName, int quantity) {
		super(orderId, customerName, quantity);
	}

	@Override
	public void placeOrder() {
		System.out.println("Order is placed for Biryani");
	}

	@Override
	public void calculateBill() {
		System.out.println("Total Bill : " + (getQuantity()*120));
	}

	@Override
	public void displayDetails() {
		System.out.println("----Biryani Orders----");
		System.out.println("Order Id :" + getOrderId());
		System.out.println("Customer Name : " + getCustomerName());
		System.out.println("Quantity   :" + getQuantity());
		placeOrder();
		calculateBill();
		
	}
	
}

