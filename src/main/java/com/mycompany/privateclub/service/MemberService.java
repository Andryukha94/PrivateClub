package com.mycompany.privateclub.service;

import com.mycompany.privateclub.model.Member;
import com.mycompany.privateclub.model.QrCode;
import com.mycompany.privateclub.repository.MemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Transactional(readOnly = true)
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Member getMember(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Transactional
    public Member createMember(Member member) {
        QrCode qrCode = new QrCode();
        qrCode.setCode(UUID.randomUUID());
        qrCode.setMember(member);
        member.setQrCode(qrCode);
        return memberRepository.save(member);
    }

    @Transactional
    public Member updateMember(Long id, Member updated) {
        Member member = getMember(id);
        member.setLastName(updated.getLastName());
        member.setFirstName(updated.getFirstName());
        member.setMiddleName(updated.getMiddleName());
        return memberRepository.save(member);
    }

    @Transactional
    public void deleteMember(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        memberRepository.deleteById(id);
    }
}