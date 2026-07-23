package com.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo2 {

	public static void main(String[] args) {

		List<Integer> li=Arrays.asList(2,5,34,23,67,89,56);
		List<Integer> l=li.stream()
				          .filter(a->a%2==0)
				          .collect(Collectors.toList());
		System.out.println(l);
		System.out.println("*******************************");
		
		List<String> l1=Arrays.asList("kavya","navya","divya","bhavya","sravya","Karthik","swapna");
		l1.stream().filter(s->!s.contains("vya")).collect(Collectors.toList());
		System.out.println(l1);
	}

}
