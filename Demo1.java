package com.StreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo1 {

	public static void main(String[] args) {

		List<Integer> li=new ArrayList<>();
		li.add(23);
		li.add(02);
		li.add(34);
		li.add(93);
		li.add(98);
		li.add(83);
		li.add(53);
		li.add(06);
		li.add(77);
		System.out.println(li);
		
		Stream<Integer> s=li.stream();
		Stream<Integer> s1=s.filter(i->i%2==0);
		List<Integer>l2=s1.collect(Collectors.toList());
		System.out.println(l2);
	}

}
