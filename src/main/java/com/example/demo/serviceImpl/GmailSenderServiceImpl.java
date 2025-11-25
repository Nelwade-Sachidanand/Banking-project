package com.example.demo.serviceImpl;

import com.example.demo.service.GmailSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class GmailSenderServiceImpl implements GmailSenderService {

    @Autowired
    JavaMailSender javaMailSender;

    @Override
    public void sendMail(String to, String Subject, String body) {
        SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
        simpleMailMessage.setTo(to);
        simpleMailMessage.setSubject(Subject);
        simpleMailMessage.setText(body);

        javaMailSender.send(simpleMailMessage);


    }
}
