package com.wipro.sindhu.Static_Interface;


interface My_Interface{
	static void greet() {
		System.out.println("Hello from my interface");
	}
}
public class Static_Interface {

	public static void main(String[] args) {
		
		 My_Interface.greet(); 

	}

}
