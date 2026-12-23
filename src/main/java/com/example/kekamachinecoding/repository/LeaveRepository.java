package com.example.kekamachinecoding.repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository 
public class LeaveRepository {
    private Map<String, String> storage = new HashMap<>();
    private Map<String, Integer> leavesdb = new HashMap<>(
        {"emp-101": 5}, {"emp-102": 0}
    );

    public String getStatusOfLeaveId(String leaveId){
        return storage.get(leaveId);
    }

    public Integer getLeavesPendingByEmployeeId(String employeeId){
        return leavesdb.get(employeeId);
    }

    //storage
    public String saveLeaves(String leaveId){
        storage.put(leaveId, "PENDING");

        return "ADDED";
    }

    //leavesdb
    // leavesdb.put("emp-101", 5);
    // leavesdb.put("emp-102", 1);

}
