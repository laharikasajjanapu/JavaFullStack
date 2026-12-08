package com.oops;

public class OrderManagement {

	public static void main(String[] args) {
		Order p1=new PizzaOrders(1234,"Laharika",2);
		Order burger=new BurgerOrders(3445,"Vennela",1);
		Order biryani=new BiryaniOrders(12344,"Laharika",3);
		
		p1.displayDetails();
		burger.displayDetails();
		biryani.displayDetails();

	}

}
