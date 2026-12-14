package com.leavemanagement.leave_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.leavemanagement.leave_management_system.dto.LeaveRequest;
import com.leavemanagement.leave_management_system.dto.LeaveStatus;
import com.leavemanagement.leave_management_system.repository.LeaveRequestRepository;

@Repository
public class LeaveRequestDao {

    private final LeaveRequestRepository leaveRequestRepository;

    public LeaveRequestDao(LeaveRequestRepository leaveRequestRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
    }

    public LeaveRequest saveLeaveRequest(LeaveRequest leaveRequest) {
        return leaveRequestRepository.save(leaveRequest);
    }

    public Optional<LeaveRequest> getLeaveRequestById(Long id) {
        return leaveRequestRepository.findById(id);
    }

    public List<LeaveRequest> getLeaveRequestsByEmployeeId(Long employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }

    public List<LeaveRequest> getPendingRequestsByManagerId(Long managerId) {
        return leaveRequestRepository.findByEmployeeManagerIdAndStatus(managerId, LeaveStatus.PENDING);
    }
}