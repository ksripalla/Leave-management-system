package com.leavemanagement.leave_management_system.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.leavemanagement.leave_management_system.dto.LeaveRequest;
import com.leavemanagement.leave_management_system.service.LeaveRequestService;

@RestController
@RequestMapping("/leave-requests")
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    public LeaveRequestController(LeaveRequestService leaveRequestService) {
        this.leaveRequestService = leaveRequestService;
    }

    @PostMapping("/apply")
    public LeaveRequest applyLeave(@RequestParam Long employeeId,
            @RequestParam Long leaveTypeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam String reason) {
        return leaveRequestService.applyLeave(employeeId, leaveTypeId, fromDate, toDate, reason);
    }

    @GetMapping("/employee/{employeeId}")
    public List<LeaveRequest> getLeavesByEmployee(@PathVariable Long employeeId) {
        return leaveRequestService.getLeavesByEmployee(employeeId);
    }

    @GetMapping("/pending/manager/{managerId}")
    public List<LeaveRequest> getPendingForManager(@PathVariable Long managerId) {
        return leaveRequestService.getPendingRequestsForManager(managerId);
    }

    @PutMapping("/{requestId}/approve")
    public LeaveRequest approveLeave(@PathVariable Long requestId,
            @RequestParam Long managerId,
            @RequestParam(required = false) String comment) {
        return leaveRequestService.approveLeave(requestId, managerId, comment);
    }

    @PutMapping("/{requestId}/reject")
    public LeaveRequest rejectLeave(@PathVariable Long requestId,
            @RequestParam Long managerId,
            @RequestParam(required = false) String comment) {
        return leaveRequestService.rejectLeave(requestId, managerId, comment);
    }
}