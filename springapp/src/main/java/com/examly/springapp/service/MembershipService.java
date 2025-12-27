package com.examly.springapp.service;

import com.examly.springapp.model.Membership;

public interface MembershipService {
    Membership saveMembership(Membership membership);
    Membership getMembershipById(Long id);
}