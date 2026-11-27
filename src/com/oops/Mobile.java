package com.oops;

//Object Class Methods
public class Mobile extends Object{

	public static void main(String[] args) {
		Mobile m=new Mobile();
		
		System.out.println(m);//com.oops.Mobile@2b2fa4f7
		
		int a=0x2b2fa4f7;
		System.out.println(a);//724542711
		
		System.out.println(m.getClass());//class com.oops.Mobile
		System.out.println(m.hashCode());//724542711
		
		Mobile m1=new Mobile();
		Mobile m2=m1;
		System.out.println(m.equals(m1));//false
		System.out.println(m2.equals(m1));//true

	}

}
