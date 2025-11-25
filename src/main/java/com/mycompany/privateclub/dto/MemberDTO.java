package com.mycompany.privateclub.dto;

import java.util.UUID;

public class MemberDTO {

    private Long id;
    private String lastName;
    private String firstName;
    private String middleName;
    private UUID qrCode;

    public MemberDTO() {}

    public MemberDTO(Long id, String lastName, String firstName, String middleName, UUID qrCode) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.qrCode = qrCode;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }
    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public UUID getQrCode() {
        return qrCode;
    }
    public void setQrCode(UUID qrCode) {
        this.qrCode = qrCode;
    }
}