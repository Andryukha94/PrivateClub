package com.mycompany.privateclub.controller;

import com.mycompany.privateclub.dto.MemberDTO;
import com.mycompany.privateclub.mapper.MemberMapper;
import com.mycompany.privateclub.service.QrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/qrcodes")
@RequiredArgsConstructor
public class QrCodeController {

    private final QrCodeService qrCodeService;
    private final MemberMapper memberMapper;

    @PostMapping("/check")
    public MemberDTO check(@RequestParam String code) {
        return memberMapper.toDto(qrCodeService.checkAndRotate(code));
    }
}