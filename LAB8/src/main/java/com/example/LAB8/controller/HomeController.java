package com.example.LAB8.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Chỉ giữ lại hàm này
    @GetMapping("/admin/home/index")
    public String adminHome() {
        return "admin/index";
    }

    // ĐÃ XÓA HÀM LOGOFF Ở ĐÂY ĐỂ TRÁNH XUNG ĐỘT
}