package com.prep;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MapVsFlatMap {
	public static void main(String[] args) {
		Integer array [][] = {{1,2,3},{4,6,4,55,6,7},{27,572,4,5,5}};
		List<String> citeisWorksedIn1 = new ArrayList<>();
		citeisWorksedIn1.add("Mumbai");
		citeisWorksedIn1.add("Kolkata");
		citeisWorksedIn1.add("Pune");
		Employee employee1 = new Employee(1, "Haren", citeisWorksedIn1);
		
		List<String> citeisWorksedIn2 = new ArrayList<>();
		citeisWorksedIn2.add("Bangalore");
		citeisWorksedIn2.add("Chennai");
		citeisWorksedIn2.add("Kolkata");
		Employee employee2 = new Employee(2, "Prakhar", citeisWorksedIn2);
		
		List<String> citeisWorksedIn3 = new ArrayList<>();
		citeisWorksedIn3.add("Noida");
		citeisWorksedIn3.add("Bangalore");
		citeisWorksedIn3.add("Pune");
		Employee employee3 = new Employee(3, "Shiraaz", citeisWorksedIn3);
		
		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(employee1);
		employeeList.add(employee2);
		employeeList.add(employee3);
		
		List<String> cities = employeeList.stream().flatMap(e -> e.citiesWorkedIn.stream()).collect(Collectors.toList());
		System.out.println("cities worked are " +cities);
		List<Integer> flatArray = Stream.of(array).flatMap(Arrays::stream).collect(Collectors.toList());
		System.out.println(flatArray);
	}
}
