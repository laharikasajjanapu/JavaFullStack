package com.collectionsframework;

import java.util.Stack;

public class TestStackDemo1 {

	public static void main(String[] args) {
		
		Stack<String> books=new Stack<>();
		
//		books.pop(); //EmptyStackException
		
//		books.peek(); //EmptyStackException
		
//		System.out.println(books.search("Spring")); //-1
		
//		Pushes an item onto the top of this stack.
		books.push("Java");
		books.push("Spring");
		books.push("Spring Boot");
		books.push("React");
		
//		Removes the object at the top of this stack and returns that object as the value of this function.
		System.out.println(books.pop());
		System.out.println(books);
		
//		Looks at the object at the top of this stack without removing it from the stack
		System.out.println(books.peek());
		
		
//		Returns the 1-based position where an object is on this stack.
		System.out.println(books.search("Spring")); //2
		
//		Tests if this stack is empty.
		System.out.println(books.empty());
		
		
		if(books.empty()) {
			books.push("Microservices");
		}
		
		else {
			books.push("FED");
		}
		
		System.out.println(books);
	}

}
