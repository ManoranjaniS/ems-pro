package com.nexrus.ems.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Employee")
public class Employee {
 
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(name="EmployeeCode")
	private String EmployeeCode;
	
	@Column(name="firstName")
	private String FirstName;
	
	@Column(name="LastName")
	private String LastName;
	
	@Column(unique=true)
//	@unique=("true")
	private String Email;
	
	@Column(name="Department")
	private String Department;
	
	@Column(name="Designation")
	private String Designation;
	
	@Column(name="Salary")
	private double Salary;
	
	@Column(name="date_of_join")
	private String doj;
	
	@Column (name="status")
	private String status;
	
}



/*id
employeeCode
firstName
lastName
email
department
designation
salary
dateOfJoining
status
*/