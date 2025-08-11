package com.wipro.sindhu.Java_8_Features;

import java.util.ArrayList;

public class With_Lamda_Expression {
	
	public static void main(String[] args) {
		
		greetings g= ()-> System.out.println("Hello Good Mornig");
		g.greet();
		
		
		ArrayList<String>	arrayList=new ArrayList<>();
		
		arrayList.add("Sindhu");
		arrayList.add("Priya");
		arrayList.add("Jyothi");
		
		for(String n:arrayList)
		{
			System.out.println(n);
		}
		
		
		
		// with lamdaExpression
		arrayList.forEach(n->System.out.println(n));
	}

}
