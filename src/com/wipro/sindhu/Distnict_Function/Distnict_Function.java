package com.wipro.sindhu.Distnict_Function;
import java.util.Arrays;
import java.util.List;

public class Distnict_Function {

	public static void main(String[] args) {
		
		//Taking input
		List<Integer> nums = Arrays.asList(3,2,4,5,6,7,8,9,0,1);
		
		//Logic
		int finalResult =nums.stream()
				.distinct()
				.filter(n->n%2==1)
		       .sorted()
	           .map(n->n*4)
	           .reduce(0,(x,y)->x+y);
		System.out.println("Input is : " +nums);
		System.out.println("The Distnict_Function Final Result is : "+finalResult);

	}

}
