package com.example.LAB1;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AuthController {
    @Autowired
    HttpServletRequest request; // [cite: 36]

    @RequestMapping("/login/form") //
    public String form() {
        return "login";
    }

    @RequestMapping("/login/check") // [cite: 35, 36]
    public String login(Model model) {
        String user = request.getParameter("username"); // [cite: 36]
        String pass = request.getParameter("password"); // [cite: 36]

        if ("poly".equals(user) && "123".equals(pass)) { // [cite: 30]
            model.addAttribute("message", "Đăng nhập thành công!"); // [cite: 37]
        } else {
            model.addAttribute("message", "Đăng nhập thất bại!"); // [cite: 37]
        }
        return "login";
    }
}