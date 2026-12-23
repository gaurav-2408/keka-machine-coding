package com.example.kekamachinecoding.service;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.kekamachinecoding.dto.LeaveResponseDTO;
import com.example.kekamachinecoding.model.Leave;
import com.example.kekamachinecoding.repository.LeaveRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class LeavesService {
    
    private final LeaveRepository leaveRepository;


    public ResponseEntity<Leave> approveLeaveService(String leaveId, String employeeId, Integer requestNumberOfDaysOfLeave){
        LeaveResponseDTO currntLeave = new LeaveResponseDTO(leaveId, employeeId, );
        String status = leaveRepository.getStatusOfLeaveId(leaveId);
        
        if("PENDING".equalsIgnoreCase(status)){
            if(leaveRepository.getLeavesPendingByEmployeeId(employeeId) <= 0){
                currntLeave.setStatus("REJECTED");

            }
            else{
                
            }
        }
        else if("APPROVED".equalsIgnoreCase(status)){
            throw new LeaveAlreadyApprovedException();
        }
        else
            throw new LeaveAlreadyRejectedException();

    }
}
