package com.prep.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamExample2 {
	
	public static void main(String[] args) {
		int arr[] = {1,4,6,2,3,10};
		
		Arrays.asList(arr).stream();
		String result = IntStream.range(0, 10)
				.map(i -> i*2)
				.mapToObj(String::valueOf)
				.collect(Collectors.joining(", "));
		System.out.println(result);
		
		Employee e = new Employee('c',5000,"p1");
		Employee e1 = new Employee('a',7000,"p2");
		Employee e2 = new Employee('y',6000,"p3");
		Employee e3 = new Employee('f',1000,"p3");
		List<Employee> empList = new ArrayList<>();
		empList.add(e1);
		empList.add(e);
		empList.add(e2);
		empList.add(e3);
		
		
		Employee emp1 =  empList.stream().filter(emp->emp.getSalary()>5000).findFirst().get();
		System.out.println("first emp "+ emp1);
		Employee emp2 =  empList.stream().sorted((x,y)->Integer.compare(y.getSalary(), x.getSalary())).skip(1).findFirst().get();
		empList.stream().sorted((Comparator.comparingInt(Employee::getSalary).reversed()));
		
		
		List<Employee> empList1 =empList.stream().sorted((x,y)->Character.compare(x.getEmp_id(), y.getEmp_id())).collect(Collectors.toList());
		Employee emp3 =empList.stream().sorted((x,y)->Character.compare(x.getEmp_id(), y.getEmp_id())).skip(2).findFirst().get();
		
		System.out.println("second emp "+ emp2);
		System.out.println("Emp after shorting by id third emp "+ empList1);
		
		System.out.println("3rd employee " + emp3.getEmp_id());
		
	}

}
