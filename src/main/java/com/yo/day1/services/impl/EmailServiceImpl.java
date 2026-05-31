package com.yo.day1.services.impl;

import com.yo.day1.services.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender javaMailSender;

    @Override
    public void sendVerificationEmail(String to, String token) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Mã xác thực tài khoản YoEdu");
        message.setText("Chào bạn,\n\nMã xác thực tài khoản của bạn là: " + token + "\n\nMã này sẽ hết hạn trong 24 giờ.\n\nTrân trọng,\nYoEdu Team");
        javaMailSender.send(message);
    }
}
