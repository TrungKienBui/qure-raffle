package org.example.qurerafflesystem.Services;

import org.example.qurerafflesystem.Models.Member;
import org.example.qurerafflesystem.Repositories.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {
    @Autowired
    private MemberRepository memberRepository;

    public Boolean isExistByEmailOrPhone(String email, String phoneNumber) {
        return !memberRepository.findByEmailOrPhoneNumber(email, phoneNumber).isEmpty();
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member save(Member member) {
        return memberRepository.save(member);
    }
}
