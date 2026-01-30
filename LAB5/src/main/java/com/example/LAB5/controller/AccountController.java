package com.example.LAB5.controller;

import com.example.LAB5.service.CookieService;
import com.example.LAB5.service.ParamService;
import com.example.LAB5.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AccountController {
    @Autowired
    CookieService cookieService;
    @Autowired
    ParamService paramService;
    @Autowired
    SessionService sessionService;

    // SỬA TÊN: đổi thành loginForm
    @GetMapping("/account/login")
    public String loginForm(Model model) {
        // Tự động điền username từ cookie nếu có
        String user = cookieService.getValue("user");
        if(!user.isEmpty()){
            model.addAttribute("username", user);
            model.addAttribute("checked", true); // Checkbox remember
        }
        return "account/login";
    }

    // SỬA TÊN: đổi thành loginSubmit
    @PostMapping("/account/login")
    public String loginSubmit(Model model) {
        String un = paramService.getString("username", "");
        String pw = paramService.getString("password", "");
        boolean rm = paramService.getBoolean("remember", false);

        if (un.equals("poly") && pw.equals("123")) {
            sessionService.set("username", un);
            if (rm) {
                cookieService.add("user", un, 10 * 24); // 10 ngày
            } else {
                cookieService.remove("user");
            }
            model.addAttribute("message", "Login successfully!");
        } else {
            model.addAttribute("message", "Invalid username or password");
        }
        return "account/login";
    }
}