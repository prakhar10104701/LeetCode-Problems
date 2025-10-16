package com.prep.java8;

import java.util.Objects;

public class Employee {
	private char emp_id;
	private int salary;
	private String employeeName;
	
	
	
	public Employee(char emp_id, int salary, String employeeName) {
		super();
		this.emp_id = emp_id;
		this.salary = salary;
		this.employeeName = employeeName;
	}
	public char getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(char emp_id) {
		this.emp_id = emp_id;
	}
	public int getSalary() {
		return salary;
	}
	
	
	
	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", salary=" + salary + ", employeeName=" + employeeName + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(emp_id, employeeName, salary);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return emp_id == other.emp_id && employeeName == other.employeeName && salary == other.salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	
	
}
