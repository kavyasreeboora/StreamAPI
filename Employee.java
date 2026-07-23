package com.StreamAPI;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class EmployeeDemo{
	private Integer EmployeeID;
	private String EmployeeName;
	private String Department;
	private Double Salary;
	public Integer getEmployeeID() {
		return EmployeeID;
	}
	public void setEmployeeID(Integer employeeID) {
		EmployeeID = employeeID;
	}
	public String getEmployeeName() {
		return EmployeeName;
	}
	public void setEmployeeName(String employeeName) {
		EmployeeName = employeeName;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public Double getSalary() {
		return Salary;
	}
	public void setSalary(Double salary) {
		Salary = salary;
	}
	public EmployeeDemo(Integer employeeID, String employeeName,
			String department, Double salary) {
		super();
		EmployeeID = employeeID;
		EmployeeName = employeeName;
		Department = department;
		Salary = salary;
	}

    @Override
    public String toString() {
        return "\nEmployee ID: " + EmployeeID +
                "\nEmployee Name: " + EmployeeName +
                "\nDepartment: " + Department +
                "\nSalary: " + Salary;
    }

}

public class Employee {

	public static void main(String[] args) {
		List<EmployeeDemo> employees = new ArrayList<>();

        employees.add(new EmployeeDemo(1, "Kavya", "HR", 35000.00));
        employees.add(new EmployeeDemo(2, "Rahul", "IT", 60000.00));
        employees.add(new EmployeeDemo(3, "Sneha", "Finance", 45000.00));
        employees.add(new EmployeeDemo(4, "Arjun", "Testing", 30000.00));
        employees.add(new EmployeeDemo(5, "Priya", "Development", 75000.00));

        // Highest Paid Employee
        Optional<EmployeeDemo> highest = employees.stream()
                .max(Comparator.comparing(EmployeeDemo::getSalary));

        System.out.println("Highest Paid Employee:");
        highest.ifPresent(System.out::println);

        System.out.println();

        // Lowest Paid Employee
        Optional<EmployeeDemo> lowest = employees.stream()
                .min(Comparator.comparing(EmployeeDemo::getSalary));

        System.out.println("Lowest Paid Employee:");
        lowest.ifPresent(System.out::println);
    }
	}
