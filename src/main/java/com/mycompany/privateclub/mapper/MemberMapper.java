package com.mycompany.privateclub.mapper;

import com.mycompany.privateclub.dto.MemberDTO;
import com.mycompany.privateclub.model.Member;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {

    public MemberDTO toDto(Member member) {
        return new MemberDTO(
                member.getId(),
                member.getLastName(),
                member.getFirstName(),
                member.getMiddleName(),
                member.getQrCode().getCode()
        );
    }

    public Member toEntity(MemberDTO memberDTO) {
        Member member = new Member();
        member.setId(memberDTO.getId());
        member.setLastName(memberDTO.getLastName());
        member.setFirstName(memberDTO.getFirstName());
        member.setMiddleName(memberDTO.getMiddleName());
        return member;
    }
}