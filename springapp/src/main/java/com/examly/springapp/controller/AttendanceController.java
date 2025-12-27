package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Attendance;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    
    @GetMapping("/{id}")
    public Attendance getAttendance(@PathVariable Long id) {
        return new Attendance();
    }
}