package com.leavemanagement.leave_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.leavemanagement.leave_management_system.dao.EmployeeDao;
import com.leavemanagement.leave_management_system.dto.Employee;
import com.leavemanagement.leave_management_system.exception.BadRequestException;
import com.leavemanagement.leave_management_system.exception.ResourceNotFoundException;

@Service
public class EmployeeService {

    private final EmployeeDao employeeDao;

    public EmployeeService(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    public Employee addEmployee(Employee employee, Long managerId) {
        if (employeeDao.getEmployeeByEmail(employee.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists: " + employee.getEmail());
        }
        if (managerId != null) {
            Employee manager = employeeDao.getEmployeeById(managerId)
                    .orElseThrow(() -> new ResourceNotFoundException("Manager not found with id " + managerId));
            employee.setManager(manager);
        }
        return employeeDao.saveEmployee(employee);
    }

    public Employee getEmployeeById(Long id) {
        return employeeDao.getEmployeeById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    }

    public List<Employee> getAllEmployees() {
        return employeeDao.getAllEmployees();
    }

    public List<Employee> getEmployeesByManager(Long managerId) {
        return employeeDao.getEmployeesByManagerId(managerId);
    }
}