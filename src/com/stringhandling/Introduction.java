package com.stringhandling;


public class Introduction {
	
	public static void main(String[] args) {
		
//		Creating a String in : Four ways
//		1. Using Literals
		String s1="Java";
		String s2="Java";
		
//		2. Using new Keyword
		String s3=new String("Java");
		String s4=new String("Java");
		
//		3. concatenation
		
		String s5=s1 + s2;
		
		
		
		String s8="Java";
		String s9="Ja" + "va";
		
//		Because "Ja" + "va" consists of compile-time constant String literals ,
//		so the compiler can resolve it as "Java" and use the pooled String
		
		System.out.println(s1==s2);//true
		
		String s10="Java";
		String s11=s10+"va";
		
//		Because s3 is created through runtime concatenation and is not
//		automatically the same as pooled "Java"
		
		System.out.println(s3==s4);//false
		
//		4. Reassigning the Strings
		String s6="Laharika";
		String s7=s6;
		
		
//		Java intentionally hides direct memory addresses because the JVM manages memory. 
//		Objects can also be moved by the garbage collector.
		
		System.out.println(s1);
		
//		object hash code ,  not its memory address 
		System.out.println(s2.hashCode());
		System.out.println(s3);
		
//		This gives an identity-based integer, but it is still not the actual memory address.
		System.out.println(System.identityHashCode(s4));
		System.out.println(s5);
		System.out.println(s6.hashCode());
		System.out.println(s7);
	}

}
