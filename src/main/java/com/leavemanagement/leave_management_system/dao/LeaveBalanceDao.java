package com.leavemanagement.leave_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.leavemanagement.leave_management_system.dto.LeaveBalance;
import com.leavemanagement.leave_management_system.repository.LeaveBalanceRepository;

@Repository
public class LeaveBalanceDao {

    private final LeaveBalanceRepository leaveBalanceRepository;

    public LeaveBalanceDao(LeaveBalanceRepository leaveBalanceRepository) {
        this.leaveBalanceRepository = leaveBalanceRepository;
    }

    public LeaveBalance saveLeaveBalance(LeaveBalance leaveBalance) {
        return leaveBalanceRepository.save(leaveBalance);
    }

    public List<LeaveBalance> getBalancesByEmployeeId(Long employeeId) {
        return leaveBalanceRepository.findByEmployeeId(employeeId);
    }

    public Optional<LeaveBalance> getBalance(Long employeeId, Long leaveTypeId, int year) {
        return leaveBalanceRepository.findByEmployeeIdAndLeaveTypeIdAndYear(employeeId, leaveTypeId, year);
    }
}