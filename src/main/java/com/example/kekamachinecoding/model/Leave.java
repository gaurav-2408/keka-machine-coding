package com.example.kekamachinecoding.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
public class Leave {
    
    private final String id;

    private final String employeeId;

    private final Integer days;

    private final String reason;
}
