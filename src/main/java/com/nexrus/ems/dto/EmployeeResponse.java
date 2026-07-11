package com.nexrus.ems.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class EmployeeResponse {

	
	@NotBlank(message="Name is mandatory")
	public String  firstname;
	
	public String lastname;
	@Email
	public String email;
	public String department;
	public String designation;
	public String doj;
	public String status;
	
	
}


/* employeeCode
firstName
lastName
email
department
designation
salary
dateOfJoining
status

 */
