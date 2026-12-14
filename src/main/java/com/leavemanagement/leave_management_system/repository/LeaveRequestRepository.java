package com.leavemanagement.leave_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.leavemanagement.leave_management_system.dto.LeaveRequest;
import com.leavemanagement.leave_management_system.dto.LeaveStatus;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployeeId(Long employeeId);

    List<LeaveRequest> findByEmployeeManagerIdAndStatus(Long managerId, LeaveStatus status);
}