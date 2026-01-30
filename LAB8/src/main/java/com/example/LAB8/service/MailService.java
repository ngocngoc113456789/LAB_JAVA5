package com.example.LAB8.service;

import com.example.LAB8.model.Mail; // Bạn sẽ tạo class này ở dưới hoặc để inner class như Lab
import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public interface MailService {
    void send(Mail mail);

    // Gửi mặc định
    default void send(String to, String subject, String body) {
        Mail mail = new Mail(to, subject, body);
        this.send(mail);
    }

    void push(Mail mail);

    // Xếp vào hàng đợi
    default void push(String to, String subject, String body) {
        this.push(new Mail(to, subject, body));
    }
}