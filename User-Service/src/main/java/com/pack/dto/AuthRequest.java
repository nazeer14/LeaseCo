package com.pack.dto;

import lombok.Getter;

@Getter
public class AuthRequest {
    private String phoneNumber;

    private String otp;
}
