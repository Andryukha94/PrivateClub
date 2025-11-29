package com.mycompany.privateclub.service;

import com.mycompany.privateclub.exception.MemberNotFoundException;
import com.mycompany.privateclub.model.Member;
import com.mycompany.privateclub.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QrCodeService {

    private final MemberRepository memberRepository;

    @Transactional
    public Member checkAndRotate(String code) {
        UUID uuid = UUID.fromString(code);
        Member member = memberRepository.findByQrCodeCode(uuid)
                .orElseThrow(() -> new MemberNotFoundException());

        member.getQrCode().setCode(UUID.randomUUID());
        return memberRepository.save(member);
    }
}