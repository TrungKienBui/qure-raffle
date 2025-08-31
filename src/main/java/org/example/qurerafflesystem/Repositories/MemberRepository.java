package org.example.qurerafflesystem.Repositories;

import org.example.qurerafflesystem.Models.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByEmailOrPhoneNumber(String email, String phoneNumber);

    List<Member> getMemberByEmailOrPhoneNumber(String email, String phoneNumber);
}
