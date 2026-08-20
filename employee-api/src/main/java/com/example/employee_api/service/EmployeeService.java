package com.example.employee_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.employee_api.entity.Employee;
import com.example.employee_api.repository.EmployeeRepository;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employee) {
        Employee existingEmployee = repository.findById(id).orElse(null);
        if (existingEmployee != null) {
            existingEmployee.setFirstName(employee.getFirstName());
            existingEmployee.setLastName(employee.getLastName());
            existingEmployee.setEmail(employee.getEmail());
            existingEmployee.setDepartment(employee.getDepartment());
            existingEmployee.setSalary(employee.getSalary());
            existingEmployee.setCity(employee.getCity());
            return repository.save(existingEmployee);
        }
        return null;
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
    public Page<Employee> searchEmployees(String email, String department, String city, Double minSalary, Double maxSalary, Pageable pageable) {
        if (email != null && !email.isEmpty()) {
            return repository.findByEmailContaining(email, pageable);
        } else if (department != null && !department.isEmpty()) {
            return repository.findByDepartmentNameContaining(department, pageable);
        } else if (city != null && !city.isEmpty()) {
            return repository.findByCityContaining(city, pageable);
        } else if (minSalary != null && maxSalary != null) {
            return repository.findBySalaryBetween(minSalary, maxSalary, pageable);
        } else {
            return repository.findAll(pageable);
        }
    }
}
