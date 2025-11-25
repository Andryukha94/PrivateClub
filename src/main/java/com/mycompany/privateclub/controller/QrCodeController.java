package com.mycompany.privateclub.controller;

import com.mycompany.privateclub.dto.MemberDTO;
import com.mycompany.privateclub.model.Member;
import com.mycompany.privateclub.service.QrCodeService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/qrcodes")
public class QrCodeController {

    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @PostMapping("/check")
    public MemberDTO check(@RequestParam String code) {
        UUID uuid = UUID.fromString(code);
        Member member = qrCodeService.checkAndRotate(uuid);
        return toDto(member);
    }

    private MemberDTO toDto(Member member) {
        return new MemberDTO(
                member.getId(),
                member.getLastName(),
                member.getFirstName(),
                member.getMiddleName(),
                member.getQrCode().getCode()
        );
    }
}