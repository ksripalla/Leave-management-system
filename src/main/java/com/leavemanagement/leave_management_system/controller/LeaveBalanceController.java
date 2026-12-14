package com.leavemanagement.leave_management_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.leavemanagement.leave_management_system.dto.LeaveBalance;
import com.leavemanagement.leave_management_system.service.LeaveBalanceService;

@RestController
@RequestMapping("/leave-balances")
public class LeaveBalanceController {

    private final LeaveBalanceService leaveBalanceService;

    public LeaveBalanceController(LeaveBalanceService leaveBalanceService) {
        this.leaveBalanceService = leaveBalanceService;
    }

    @PostMapping
    public LeaveBalance createBalance(@RequestParam Long employeeId,
            @RequestParam Long leaveTypeId,
            @RequestParam int year) {
        return leaveBalanceService.createBalance(employeeId, leaveTypeId, year);
    }

    @GetMapping("/employee/{employeeId}")
    public List<LeaveBalance> getBalancesByEmployee(@PathVariable Long employeeId) {
        return leaveBalanceService.getBalancesByEmployee(employeeId);
    }
}