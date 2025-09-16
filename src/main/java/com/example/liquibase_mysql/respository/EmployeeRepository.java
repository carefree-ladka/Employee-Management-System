package com.example.liquibase_mysql.respository;

import com.example.liquibase_mysql.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
