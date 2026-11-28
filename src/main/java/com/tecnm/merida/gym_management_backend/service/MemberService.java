package com.tecnm.merida.gym_management_backend.service;

import com.tecnm.merida.gym_management_backend.entity.Member;
import com.tecnm.merida.gym_management_backend.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Member> getAll() {
        return (List<Member>) memberRepository.findAll();
    }

    public Optional<Member> getMember(Integer id) {
        return memberRepository.findById(id);
    }

    public Member save(Member member) {
        validate(member);
        if (member.getPassword() == null || member.getPassword().isBlank()) {
            throw new IllegalArgumentException("password is required");
        }
        member.setId(null);
        if (member.getActive() == null) {
            member.setActive(true);
        }
        member.setPassword(passwordEncoder.encode(member.getPassword()));
        return memberRepository.save(member);
    }

    public Optional<Member> update(Integer id, Member member) {
        return getMember(id).map(existingMember -> {
            validate(member);
            member.setId(id);
            if (member.getActive() == null) {
                member.setActive(existingMember.getActive());
            }
            if (member.getPassword() != null && !member.getPassword().isBlank()) {
                member.setPassword(passwordEncoder.encode(member.getPassword()));
            } else {
                member.setPassword(existingMember.getPassword());
            }
            return memberRepository.save(member);
        });
    }

    public boolean delete(Integer id) {
        if (getMember(id).isPresent()) {
            memberRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    private void validate(Member member) {
        if (member.getFirstName() == null || member.getFirstName().isBlank()) {
            throw new IllegalArgumentException("firstName is required");
        }
        if (member.getLastName() == null || member.getLastName().isBlank()) {
            throw new IllegalArgumentException("lastName is required");
        }
        if (member.getEmail() == null || member.getEmail().isBlank()) {
            throw new IllegalArgumentException("email is required");
        }
    }
}