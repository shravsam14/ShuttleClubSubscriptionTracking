package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface MemberService {
    Member saveMember(Member member);
    Member getMemberById(Long id);
    List<Member> getMembers(Pageable pageable);
}