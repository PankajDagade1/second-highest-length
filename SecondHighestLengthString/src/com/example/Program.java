package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class Program {

	
	public static void main(String[] args) {
		
		String str = "I am learning Streams API in Java";
		
		
		//First largest string in above sentence
		/* String firstString = Arrays.stream(str.split(" "))
		      .sorted(Comparator.comparing(String::length).reversed())
		      .findFirst()
		      .get();
		
		System.out.println(firstString); */
		
	  Optional<String> opcString =	Arrays.stream(str.split(" "))
		      .sorted(Comparator.comparing(String::length).reversed())
		      .skip(1)
		      .findFirst();
	  
	  System.out.println(opcString.get());
	}
}
