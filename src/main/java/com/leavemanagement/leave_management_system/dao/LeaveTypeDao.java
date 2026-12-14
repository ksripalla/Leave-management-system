package com.leavemanagement.leave_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.leavemanagement.leave_management_system.dto.LeaveType;
import com.leavemanagement.leave_management_system.repository.LeaveTypeRepository;

@Repository
public class LeaveTypeDao {

    private final LeaveTypeRepository leaveTypeRepository;

    public LeaveTypeDao(LeaveTypeRepository leaveTypeRepository) {
        this.leaveTypeRepository = leaveTypeRepository;
    }

    public LeaveType saveLeaveType(LeaveType leaveType) {
        return leaveTypeRepository.save(leaveType);
    }

    public Optional<LeaveType> getLeaveTypeById(Long id) {
        return leaveTypeRepository.findById(id);
    }

    public Optional<LeaveType> getLeaveTypeByName(String name) {
        return leaveTypeRepository.findByName(name);
    }

    public List<LeaveType> getAllLeaveTypes() {
        return leaveTypeRepository.findAll();
    }
}