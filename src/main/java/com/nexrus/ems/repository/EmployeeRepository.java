package com.nexrus.ems.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexrus.ems.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository <Employee,Long>{
	
	Optional<Employee> findByEmail(String email);

	boolean existsByEmail(String email);

	List<Employee> findByDepartment(String department);

	
	List<Employee> findByStatus(String status);

	List<Employee> findByDepartmentAndStatus(String department, String status);

	boolean existsByEmployeecode(String employeecode);

	Optional<Employee> findByEmployeecode(String employeecode);
}
