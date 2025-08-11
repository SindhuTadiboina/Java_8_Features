package com.wipro.sindhu.Functional_interface;

@FunctionalInterface
interface greeting{
	void greet();
}


public class Functional_Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		greeting g = ()-> System.out.println("Hello Good Moring");
		g.greet();

	}

}
