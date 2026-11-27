package com.oops;


abstract class FoodOrder{
	
	abstract void calculateBill();
	
	abstract void prepareOrder();
}

class PizzaOrder extends FoodOrder{

	@Override
	void calculateBill() {
		System.out.println("Bill " + 300);
		
	}

	@Override
	void prepareOrder() {
		System.out.println("Preparing Pizza");
		
	}
	
	
}

class BurgerOrder extends FoodOrder{

	@Override
	void calculateBill() {
		System.out.println("Bill " + 200);
		
	}

	@Override
	void prepareOrder() {
		System.out.println("Preparing Burger");
		
	}
	
	
}

class BiryaniOrder extends FoodOrder{

	@Override
	void calculateBill() {
		System.out.println("Bill " + 150);
		
	}

	@Override
	void prepareOrder() {
		System.out.println("Preparing Biryani...");
		
	}
	
}

public class Food{
	
	public static void main(String[] args) {
		
		FoodOrder f;
		f=new PizzaOrder();
		f.prepareOrder();
		f.calculateBill();
		
		f=new BurgerOrder();
		f.prepareOrder();
		f.calculateBill();
		
		f=new BiryaniOrder();
		f.prepareOrder();
		f.calculateBill();
	}
}