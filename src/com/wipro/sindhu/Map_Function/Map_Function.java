package com.wipro.sindhu.Map_Function;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Map_Function {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> nums=Arrays.asList(4,5,6,1,0,7,15);
		//creating stream
		Stream<Integer> data=nums.stream();
		
		
		//creating Map
		//creating Stream
		Stream<Integer> mappedvalues=data.map(n->n*5);
		mappedvalues.forEach(n->System.out.println(n));
	}

}
