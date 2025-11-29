package com.mycompany.privateclub.controller;

import com.mycompany.privateclub.dto.MemberDTO;
import com.mycompany.privateclub.mapper.MemberMapper;
import com.mycompany.privateclub.model.Member;
import com.mycompany.privateclub.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;
    private final MemberMapper memberMapper;

    @GetMapping
    public List<MemberDTO> getAll() {
        return memberService.findAll().stream()
                .map(memberMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public MemberDTO getOne(@PathVariable Long id) {
        return memberMapper.toDto(memberService.findById(id));
    }

    @PostMapping
    public MemberDTO create(@Valid @RequestBody MemberDTO memberDTO) {
        Member created = memberService.create(memberDTO);
        return memberMapper.toDto(created);
    }

    @PutMapping
    public MemberDTO update(@Valid @RequestBody MemberDTO memberDTO) {
        Member updated = memberService.update(memberDTO);
        return memberMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        memberService.delete(id);
    }
}