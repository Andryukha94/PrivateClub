package com.mycompany.privateclub.service;

import com.mycompany.privateclub.dto.MemberDTO;
import com.mycompany.privateclub.exception.MemberNotFoundException;
import com.mycompany.privateclub.mapper.MemberMapper;
import com.mycompany.privateclub.model.Member;
import com.mycompany.privateclub.model.QrCode;
import com.mycompany.privateclub.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;

    @Transactional(readOnly = true)
    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Member findById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException());
    }

    @Transactional
    public Member create(MemberDTO memberDTO) {
        Member member = memberMapper.toEntity(memberDTO);

        QrCode qrCode = new QrCode();
        qrCode.setCode(UUID.randomUUID());
        qrCode.setMember(member);
        member.setQrCode(qrCode);

        return memberRepository.save(member);
    }

    @Transactional
    public Member update(MemberDTO memberDTO) {
        Member member = findById(memberDTO.getId());
        member.setLastName(memberDTO.getLastName());
        member.setFirstName(memberDTO.getFirstName());
        member.setMiddleName(memberDTO.getMiddleName());
        return memberRepository.save(member);
    }

    @Transactional
    public void delete(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new MemberNotFoundException();
        }
        memberRepository.deleteById(id);
    }
}