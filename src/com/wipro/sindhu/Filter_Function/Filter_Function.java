package com.wipro.sindhu.Filter_Function;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Filter_Function {

	public static void main(String[] args) {
		
		
		List<Integer> nums=Arrays.asList(4,5,6,1,0,7,15);
		
		Stream<Integer> s1=nums.stream()
				.filter(n->n%2==1)
		       .sorted()
	           .map(n->n*4);
		
		s1.forEach(n->System.out.println(n));

	}

}
