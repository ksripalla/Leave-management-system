package com.leavemanagement.leave_management_system.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.leavemanagement.leave_management_system.dao.EmployeeDao;
import com.leavemanagement.leave_management_system.dao.LeaveBalanceDao;
import com.leavemanagement.leave_management_system.dao.LeaveRequestDao;
import com.leavemanagement.leave_management_system.dao.LeaveTypeDao;
import com.leavemanagement.leave_management_system.dto.Employee;
import com.leavemanagement.leave_management_system.dto.LeaveBalance;
import com.leavemanagement.leave_management_system.dto.LeaveRequest;
import com.leavemanagement.leave_management_system.dto.LeaveStatus;
import com.leavemanagement.leave_management_system.dto.LeaveType;
import com.leavemanagement.leave_management_system.exception.BadRequestException;
import com.leavemanagement.leave_management_system.exception.ResourceNotFoundException;

@Service
public class LeaveRequestService {

    private final LeaveRequestDao leaveRequestDao;
    private final LeaveBalanceDao leaveBalanceDao;
    private final EmployeeDao employeeDao;
    private final LeaveTypeDao leaveTypeDao;

    public LeaveRequestService(LeaveRequestDao leaveRequestDao, LeaveBalanceDao leaveBalanceDao,
            EmployeeDao employeeDao, LeaveTypeDao leaveTypeDao) {
        this.leaveRequestDao = leaveRequestDao;
        this.leaveBalanceDao = leaveBalanceDao;
        this.employeeDao = employeeDao;
        this.leaveTypeDao = leaveTypeDao;
    }

    public LeaveRequest applyLeave(Long employeeId, Long leaveTypeId, LocalDate fromDate, LocalDate toDate,
            String reason) {

        if (fromDate.isAfter(toDate)) {
            throw new BadRequestException("From date cannot be after To date");
        }
        if (fromDate.getYear() != toDate.getYear()) {
            throw new BadRequestException("Leave must be within the same year");
        }

        Employee employee = employeeDao.getEmployeeById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + employeeId));
        LeaveType leaveType = leaveTypeDao.getLeaveTypeById(leaveTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave type not found with id " + leaveTypeId));

        int numberOfDays = (int) ChronoUnit.DAYS.between(fromDate, toDate) + 1;

        LeaveBalance balance = leaveBalanceDao.getBalance(employeeId, leaveTypeId, fromDate.getYear())
                .orElseThrow(() -> new ResourceNotFoundException("No leave balance found for this leave type and year"));

        int daysLeft = balance.getTotalDays() - balance.getUsedDays();
        if (numberOfDays > daysLeft) {
            throw new BadRequestException("Not enough leave balance. Days left: " + daysLeft);
        }

        LeaveRequest request = new LeaveRequest();
        request.setEmployee(employee);
        request.setLeaveType(leaveType);
        request.setFromDate(fromDate);
        request.setToDate(toDate);
        request.setNumberOfDays(numberOfDays);
        request.setReason(reason);
        return leaveRequestDao.saveLeaveRequest(request);
    }

    public List<LeaveRequest> getLeavesByEmployee(Long employeeId) {
        if (employeeDao.getEmployeeById(employeeId).isEmpty()) {
            throw new ResourceNotFoundException("Employee not found with id " + employeeId);
        }
        return leaveRequestDao.getLeaveRequestsByEmployeeId(employeeId);
    }

    public List<LeaveRequest> getPendingRequestsForManager(Long managerId) {
        return leaveRequestDao.getPendingRequestsByManagerId(managerId);
    }

    @Transactional
    public LeaveRequest approveLeave(Long requestId, Long managerId, String comment) {
        LeaveRequest request = getPendingRequestForManager(requestId, managerId);

        LeaveBalance balance = leaveBalanceDao
                .getBalance(request.getEmployee().getId(), request.getLeaveType().getId(),
                        request.getFromDate().getYear())
                .orElseThrow(() -> new ResourceNotFoundException("No leave balance found"));

        int daysLeft = balance.getTotalDays() - balance.getUsedDays();
        if (request.getNumberOfDays() > daysLeft) {
            throw new BadRequestException("Not enough leave balance. Days left: " + daysLeft);
        }

        balance.setUsedDays(balance.getUsedDays() + request.getNumberOfDays());
        leaveBalanceDao.saveLeaveBalance(balance);

        request.setStatus(LeaveStatus.APPROVED);
        request.setApprovedBy(employeeDao.getEmployeeById(managerId).get());
        request.setManagerComment(comment);
        return leaveRequestDao.saveLeaveRequest(request);
    }

    @Transactional
    public LeaveRequest rejectLeave(Long requestId, Long managerId, String comment) {
        LeaveRequest request = getPendingRequestForManager(requestId, managerId);

        request.setStatus(LeaveStatus.REJECTED);
        request.setApprovedBy(employeeDao.getEmployeeById(managerId).get());
        request.setManagerComment(comment);
        return leaveRequestDao.saveLeaveRequest(request);
    }

    private LeaveRequest getPendingRequestForManager(Long requestId, Long managerId) {
        LeaveRequest request = leaveRequestDao.getLeaveRequestById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id " + requestId));

        if (request.getStatus() != LeaveStatus.PENDING) {
            throw new BadRequestException("This request is already " + request.getStatus());
        }

        Employee manager = request.getEmployee().getManager();
        if (manager == null || !manager.getId().equals(managerId)) {
            throw new BadRequestException("Only the employee's own manager can approve or reject this request");
        }
        return request;
    }
}