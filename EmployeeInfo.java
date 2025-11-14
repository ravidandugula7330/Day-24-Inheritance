package com.codegnan.inheritance;

import java.util.Scanner;

public class EmployeeInfo extends Employee {
	double salaryperyear;
	public EmployeeInfo() {
		super("","",0);
	}
	public void inputEmployeeDetails() {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Employee name");
		this.employeeName=scanner.next();
		System.out.println("Enter designation");
		this.designation=scanner.next();
		System.out.println("Enter years of Experience");
		this.yearOfExprerience=scanner.nextInt();
		System.out.println("Salary per year");
		this.salaryperyear=scanner.nextDouble();
	}
	public void displayEmployeeInfo() {
		System.out.println("Employee Name : "+employeeName);
		System.out.println("Desigination : "+designation);
		System.out.println("Experince : "+yearOfExprerience);
		
	}
	public void calculateSalary() {
		double salary=salaryperyear*yearOfExprerience;
		System.out.println("Salary : "+salary);
	}

}
