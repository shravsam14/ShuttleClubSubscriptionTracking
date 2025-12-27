package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;
import java.util.List;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {
    
    @Autowired
    private MembershipTypeService membershipTypeService = new com.examly.springapp.service.MembershipTypeServiceImpl();
    
    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType saved = membershipTypeService.saveMembershipType(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @PutMapping("/{id}")
    public MembershipType updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        membershipType.setTypeId(id);
        return membershipTypeService.saveMembershipType(membershipType);
    }
    
    @GetMapping
    public List<MembershipType> getAllMembershipTypes() {
        return membershipTypeService.getAllMembershipTypes();
    }
    
    @GetMapping("/{id}")
    public MembershipType getMembershipType(@PathVariable Long id) {
        return membershipTypeService.getMembershipTypeById(id);
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByName(name);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price")
    public List<MembershipType> getMembershipTypesByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        return membershipTypeService.getMembershipTypesByPriceRange(min, max);
    }
    
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer duration) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByDurationGreaterThan(duration);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
}