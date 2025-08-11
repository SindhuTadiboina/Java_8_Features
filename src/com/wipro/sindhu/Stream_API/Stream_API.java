package com.wipro.sindhu.Stream_API;

import java.util.Arrays;
import java.util.*;

public class Stream_API {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> names = Arrays.asList("Sindhu", "Swathi", "Jyothi", "Radha", "Siri");
		names.stream().filter(name -> name.startsWith("S")).forEach(System.out::println);
	}

}
