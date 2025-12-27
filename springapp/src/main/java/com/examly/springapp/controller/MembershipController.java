package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Membership;

@RestController
@RequestMapping("/api/memberships")
public class MembershipController {
    
    @GetMapping("/{id}")
    public Membership getMembership(@PathVariable Long id) {
        return new Membership();
    }
}