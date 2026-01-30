package com.example.LAB8.controller;

import com.example.LAB8.model.Mail;
import com.example.LAB8.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MailController {
    @Autowired
    MailService mailService;

    // 1. GET: Hiển thị form soạn thảo mail
    // Đường dẫn: http://localhost:8080/mail/form
    @GetMapping("/mail/form")
    public String index(Model model) {
        // Tạo đối tượng Mail rỗng để bind vào form
        model.addAttribute("mail", new Mail());
        return "mail/form";
    }

    // 2. POST: Nhận dữ liệu từ form và xếp vào hàng đợi
    // Đường dẫn này được gọi khi bấm nút "Gửi" ở form
    @PostMapping("/mail/send")
    public String send(Model model, @ModelAttribute("mail") Mail mail) {
        // Xếp mail vào hàng đợi (code logic ở bài 2)
        mailService.push(mail);

        // Thông báo ra màn hình thành công
        model.addAttribute("message", "Đã xếp mail vào hàng đợi gửi tới: " + mail.getTo());
        return "mail-success";
    }
}