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
	private long id;
	
	@Column(name="employeecode")
	private String employeecode;
	
	@Column(name="firstname")
	private String firstname;
	
	@Column(name="lastname")
	private String lastname;
	
	@Column(unique=true)
//	@unique=("true")
	private String email;
	
	@Column(name="department")
	private String department;
	
	@Column(name="designation")
	private String designation;
	
	@Column(name="Salary")
	private double salary;
	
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