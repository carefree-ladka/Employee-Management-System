package com.example.liquibase_mysql.service;

import com.example.liquibase_mysql.entity.Employee;
import com.example.liquibase_mysql.respository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Employee create(Employee e) {
        return repo.save(e);
    }

    public Employee update(Long id, Employee e) {
        Employee existing = getById(id);
        existing.setName(e.getName());
        existing.setRole(e.getRole());
        existing.setSalary(e.getSalary());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}