package com.example.LAB8.service;

import com.example.LAB8.model.Mail;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class MailServiceImpl implements MailService {
    @Autowired
    JavaMailSender mailSender;

    List<Mail> queue = new ArrayList<>();

    @Override
    public void push(Mail mail) {
        queue.add(mail);
    }

    @Scheduled(fixedDelay = 500)
    public void run() {
        while (!queue.isEmpty()) {
            Mail mail = queue.remove(0);
            try {
                this.send(mail);
                System.out.println("Đã gửi mail vào hàng đợi tới: " + mail.getTo());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void send(Mail mail) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "utf-8");

            helper.setFrom(mail.getFrom());
            helper.setTo(mail.getTo());
            helper.setSubject(mail.getSubject());
            helper.setText(mail.getBody(), true);
            helper.setReplyTo(mail.getFrom());

            if (mail.getCc() != null && !mail.getCc().isEmpty()) {
                helper.setCc(mail.getCc());
            }
            if (mail.getBcc() != null && !mail.getBcc().isEmpty()) {
                helper.setBcc(mail.getBcc());
            }

            if (mail.getFilenames() != null && !mail.getFilenames().isEmpty()) {
                for (String filename : mail.getFilenames().split("[,;]+")) {
                    File file = new File(filename.trim());
                    helper.addAttachment(file.getName(), file);
                }
            }

            mailSender.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }
}