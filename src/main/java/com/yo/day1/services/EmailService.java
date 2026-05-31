package com.yo.day1.services;

public interface EmailService {
    void sendVerificationEmail(String to, String token);
}
