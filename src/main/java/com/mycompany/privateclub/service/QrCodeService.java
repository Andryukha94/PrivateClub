package com.mycompany.privateclub.service;

import com.mycompany.privateclub.model.Member;
import com.mycompany.privateclub.repository.MemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class QrCodeService {

    private final MemberRepository memberRepository;

    public QrCodeService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Transactional
    public Member checkAndRotate(UUID qrCodeValue) {
        Member member = memberRepository.findByQrCode_Code(qrCodeValue)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        member.getQrCode().setCode(UUID.randomUUID());
        memberRepository.save(member);

        return member;
    }

    @Transactional
    public Member regenerateForMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        member.getQrCode().setCode(UUID.randomUUID());
        return memberRepository.save(member);
    }
}