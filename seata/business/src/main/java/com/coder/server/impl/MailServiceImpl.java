package com.coder.server.impl;

import com.coder.entity.Mail;
import com.coder.server.MailService;
import jakarta.annotation.Resource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

public class MailServiceImpl implements MailService {
    @Resource
    private JavaMailSender javaMailSender;
    @Override
    public void sendMail(Mail mail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(mail.getFrom());
        message.setTo(mail.getTo());
        message.setSubject(mail.getSubject());
        message.setText(mail.getContent());
        message.setCc(mail.getFrom());
        javaMailSender.send(message);
    }
}
