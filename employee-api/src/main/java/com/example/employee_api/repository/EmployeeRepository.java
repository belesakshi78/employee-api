package com.example.employee_api.repository;
import com.example.employee_api.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Page<Employee> findByEmailContaining(String email, Pageable pageable);
    Page<Employee> findByDepartmentNameContaining(String department, Pageable pageable);
    Page<Employee> findByCityContaining(String city, Pageable pageable);
    Page<Employee> findBySalaryBetween(Double minSalary, Double maxSalary, Pageable pageable);
}
