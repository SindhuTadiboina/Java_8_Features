package com.wipro.sindhu.Map_Function;

import java.util.Arrays;
import java.util.List;

public class Example_2 {
	
	public static void main(String[] args) {
	
	List<Integer> nums=Arrays.asList(4,5,6,1,0,7,15);
	
	
	
	//3 stream
	//creating stream
	nums.stream()
			.sorted()
			.map(n->n*4)
			.forEach(n->System.out.println(n));
	}
}
