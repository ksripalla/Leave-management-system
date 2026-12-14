package com.leavemanagement.leave_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.leavemanagement.leave_management_system.dto.Employee;
import com.leavemanagement.leave_management_system.repository.EmployeeRepository;

@Repository
public class EmployeeDao {

    private final EmployeeRepository employeeRepository;

    public EmployeeDao(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public Optional<Employee> getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeesByManagerId(Long managerId) {
        return employeeRepository.findByManagerId(managerId);
    }
}
