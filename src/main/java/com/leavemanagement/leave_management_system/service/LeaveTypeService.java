package com.leavemanagement.leave_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.leavemanagement.leave_management_system.dao.LeaveTypeDao;
import com.leavemanagement.leave_management_system.dto.LeaveType;
import com.leavemanagement.leave_management_system.exception.BadRequestException;
import com.leavemanagement.leave_management_system.exception.ResourceNotFoundException;

@Service
public class LeaveTypeService {

    private final LeaveTypeDao leaveTypeDao;

    public LeaveTypeService(LeaveTypeDao leaveTypeDao) {
        this.leaveTypeDao = leaveTypeDao;
    }

    public LeaveType addLeaveType(LeaveType leaveType) {
        if (leaveTypeDao.getLeaveTypeByName(leaveType.getName()).isPresent()) {
            throw new BadRequestException("Leave type already exists: " + leaveType.getName());
        }
        return leaveTypeDao.saveLeaveType(leaveType);
    }

    public LeaveType getLeaveTypeById(Long id) {
        return leaveTypeDao.getLeaveTypeById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave type not found with id " + id));
    }

    public List<LeaveType> getAllLeaveTypes() {
        return leaveTypeDao.getAllLeaveTypes();
    }
}