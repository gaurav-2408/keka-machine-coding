package com.example.kekamachinecoding.dto;

import lombok.Getter;

@Getter 
public class LeaveRequestDTO {
    private  String id;

    private  String employeeId;

    private  Integer days;

    private  String reason;
}
