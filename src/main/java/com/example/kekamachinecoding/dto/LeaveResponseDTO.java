package com.example.kekamachinecoding.dto;

import lombok.Getter;
import lombok.Setter;

@Getter 
public class LeaveResponseDTO {
    
    private String leaveId;
    private String employeeId;
    private Integer days;

    @Setter 
    private String status;

}
