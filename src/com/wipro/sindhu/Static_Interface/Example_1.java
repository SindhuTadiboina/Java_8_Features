package com.wipro.sindhu.Static_Interface;

interface add2Number
{
	static int add(int a,int b)
	{
		return a+b;
	}
}
	 
	
	public class Example_1 {
		public static void main(String[] args) {
			int result=	add2Number.add(3, 5);
			System.out.print(result);
		}
}
