package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import java.util.List;

public interface MembershipTypeService {
    MembershipType saveMembershipType(MembershipType membershipType);
    MembershipType getMembershipTypeById(Long id);
    List<MembershipType> getAllMembershipTypes();
    List<MembershipType> getMembershipTypesByName(String name);
    List<MembershipType> getMembershipTypesByPriceRange(Double min, Double max);
    List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer duration);
    List<MembershipType> getMembershipTypesByPriceLessThan(Double price);
}