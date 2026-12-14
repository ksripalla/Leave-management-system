package com.leavemanagement.leave_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.leavemanagement.leave_management_system.dao.EmployeeDao;
import com.leavemanagement.leave_management_system.dao.LeaveBalanceDao;
import com.leavemanagement.leave_management_system.dao.LeaveTypeDao;
import com.leavemanagement.leave_management_system.dto.Employee;
import com.leavemanagement.leave_management_system.dto.LeaveBalance;
import com.leavemanagement.leave_management_system.dto.LeaveType;
import com.leavemanagement.leave_management_system.exception.BadRequestException;
import com.leavemanagement.leave_management_system.exception.ResourceNotFoundException;

@Service
public class LeaveBalanceService {

    private final LeaveBalanceDao leaveBalanceDao;
    private final EmployeeDao employeeDao;
    private final LeaveTypeDao leaveTypeDao;

    public LeaveBalanceService(LeaveBalanceDao leaveBalanceDao, EmployeeDao employeeDao, LeaveTypeDao leaveTypeDao) {
        this.leaveBalanceDao = leaveBalanceDao;
        this.employeeDao = employeeDao;
        this.leaveTypeDao = leaveTypeDao;
    }

    public LeaveBalance createBalance(Long employeeId, Long leaveTypeId, int year) {
        Employee employee = employeeDao.getEmployeeById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + employeeId));
        LeaveType leaveType = leaveTypeDao.getLeaveTypeById(leaveTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave type not found with id " + leaveTypeId));

        if (leaveBalanceDao.getBalance(employeeId, leaveTypeId, year).isPresent()) {
            throw new BadRequestException("Balance already exists for this employee, leave type and year");
        }

        LeaveBalance balance = new LeaveBalance();
        balance.setEmployee(employee);
        balance.setLeaveType(leaveType);
        balance.setYear(year);
        balance.setTotalDays(leaveType.getMaxDaysPerYear());
        balance.setUsedDays(0);
        return leaveBalanceDao.saveLeaveBalance(balance);
    }

    public List<LeaveBalance> getBalancesByEmployee(Long employeeId) {
        if (employeeDao.getEmployeeById(employeeId).isEmpty()) {
            throw new ResourceNotFoundException("Employee not found with id " + employeeId);
        }
        return leaveBalanceDao.getBalancesByEmployeeId(employeeId);
    }
}
