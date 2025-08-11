package com.wipro.sindhu.Reduce_Function;

import java.util.Arrays;
import java.util.List;

public class Reduce_Function {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> nums = Arrays.asList(2,1,4,5,6,7,9);
		
		int final_Result = nums.stream()
		.filter(n->n%2==1)
		.sorted()
		.map(n->n*4)
		.reduce(0,(x,y)->x+y);
		
		System.out.println(final_Result);
		
		

	}

}
