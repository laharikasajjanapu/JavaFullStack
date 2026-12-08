package com.oops;

class Device {
	
	private String brand;
	private double price;

	public void setBrand(String brand) {
		this.brand=brand;
	}
	
	public String getBrand() {
		return brand;
	}
	
	public void setPrice(double price) {
		this.price=price;
	}
	
	public double getPrice() {
		return price;
	}
	
	void displayDetails() {
		System.out.println("Brand  : " + getBrand());
		System.out.println("Price  : " + getPrice());
	}

}

class Laptop extends Device{
	String RAM;
	String processor;
	
	Laptop(String RAM, String processor) {
		this.RAM=RAM;
		this.processor=processor;
	}

	void runIDE() {
		System.out.println("Running Eclipse IDE");
	}
	
	void compileCode() {
		System.out.println("Compiling the Code");
	}
	
	void displayDetails() {
		System.out.println("Laptop Details  : " );
		System.out.println("Brand     : " + getBrand());
		System.out.println("Price     : " + getPrice());
		System.out.println("RAM       : " + RAM);
		System.out.println("Processor : " + processor);
	}
}

class Mobiles extends Device{
	
	String camera;
	String battery;
	
	Mobiles(String camera, String battery) {
		this.camera=camera;
		this.battery=battery;
	}

	void makeCall() {
		System.out.println("Making a Phone Call");
	}
	
	void takePhoto() {
		System.out.println("Taking a Photo");
	}
	
	void displayDetails() {
		System.out.println("Mobile Details  : ");
		System.out.println("Brand     : " + getBrand());
		System.out.println("Price     : " + getPrice());
		System.out.println("Camera  : " + camera);
		System.out.println("Battery : " + battery);
	}
}


public class Devices {

	public static void main(String[] args) {
		Laptop l1=new Laptop("16GB","Intel Core 5");
		Mobiles m1=new Mobiles("50MP","5000mAh");
		l1.setBrand("Dell");
		l1.setPrice(48000);
		
		m1.setBrand("Oppo");
		m1.setPrice(25000);
		
		l1.displayDetails();
		l1.runIDE();
		l1.compileCode();
		
		m1.displayDetails();
		m1.makeCall();
		m1.takePhoto();
		
		
	}

}
