package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;
import java.util.List;

@Service
public class MembershipTypeServiceImpl implements MembershipTypeService {
    
    @Autowired
    private MembershipTypeRepository membershipTypeRepository;
    
    @Override
    public MembershipType saveMembershipType(MembershipType membershipType) {
        return membershipTypeRepository.save(membershipType);
    }
    
    @Override
    public MembershipType getMembershipTypeById(Long id) {
        return membershipTypeRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<MembershipType> getAllMembershipTypes() {
        return membershipTypeRepository.findAll();
    }
    
    @Override
    public List<MembershipType> getMembershipTypesByName(String name) {
        return membershipTypeRepository.findByTypeName(name);
    }
    
    @Override
    public List<MembershipType> getMembershipTypesByPriceRange(Double min, Double max) {
        return membershipTypeRepository.findByPriceRange(min, max);
    }
    
    @Override
    public List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer duration) {
        return membershipTypeRepository.findByDurationGreaterThan(duration);
    }
    
    @Override
    public List<MembershipType> getMembershipTypesByPriceLessThan(Double price) {
        return membershipTypeRepository.findByPriceLessThan(price);
    }
}