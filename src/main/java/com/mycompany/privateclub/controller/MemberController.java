package com.mycompany.privateclub.controller;

import com.mycompany.privateclub.dto.MemberDTO;
import com.mycompany.privateclub.model.Member;
import com.mycompany.privateclub.service.MemberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public List<MemberDTO> getAll() {
        return memberService.getAllMembers().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public MemberDTO getOne(@PathVariable Long id) {
        return toDto(memberService.getMember(id));
    }

    @PostMapping
    public MemberDTO create(@RequestBody Member member) {
        return toDto(memberService.createMember(member));
    }

    @PutMapping("/{id}")
    public MemberDTO update(@PathVariable Long id, @RequestBody Member member) {
        return toDto(memberService.updateMember(id, member));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        memberService.deleteMember(id);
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