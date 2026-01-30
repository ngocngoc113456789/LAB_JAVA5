package com.example.LAB8.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Mail {
    private String from = "WebShop <shop@web.com>";
    private String to;
    private String cc;
    private String bcc;
    private String subject;
    private String body;
    private String filenames;

    public Mail(String to, String subject, String body) {
        this.to = to;
        this.subject = subject;
        this.body = body;
    }
}