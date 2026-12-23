package com.example.kekamachinecoding.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.kekamachinecoding.dto.LeaveResponseDTO;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Slf4j
@RestController 
@RequestMapping ("/api/lms") 
public class LeaveController {
    
    @PostMapping ("/leaves/{leaveId}/approve")
    public LeaveResponseDTO approve(@Valid @PathVariable leaveId, @RequestBody LeaveRequestDTO request){
        //sevice
    }
}
