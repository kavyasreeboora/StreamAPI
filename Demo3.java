package com.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Demo3 {

	public static void main(String[] args) {
  
		List<Double> Salaries=Arrays.asList(23000.00,33000.00,55000.00,20000.00,17000.00);
		List<Double> Upsalaries=Salaries.stream()
				                        .map(d->d+20000.00)	
				                        .sorted()
				                        .collect(Collectors.toList());
		System.out.println(Upsalaries);
		
		List<String>names=Arrays.asList("kavya","Swapna","Nikki","karthik","Murty");
		List<String>Updatenames=names.stream()
				                      .map(name->name+" JFS01-Vcube")
				                      .collect(Collectors.toList());
		System.out.println(Updatenames);
		
//		Updatenames.forEach(name->System.out.println(name));
		Updatenames.forEach(System.out::println);
        				
	}

}
