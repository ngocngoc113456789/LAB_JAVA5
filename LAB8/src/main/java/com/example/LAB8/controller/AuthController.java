package com.example.LAB8.controller;

import com.example.LAB8.model.Account;
import com.example.LAB8.service.AccountService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    @Autowired
    AccountService accountService;

    @Autowired
    HttpSession session;

    // 1. Hiển thị form đăng nhập
    @GetMapping("/auth/login")
    public String loginForm(Model model) {
        // Nếu đã đăng nhập rồi thì đá thẳng về trang admin luôn, không cần hiện form login nữa
        if (session.getAttribute("user") != null) {
            return "redirect:/admin/home/index";
        }
        return "auth/login";
    }

    // 2. Xử lý logic đăng nhập
    @PostMapping("/auth/login")
    public String loginProcess(Model model,
                               @RequestParam("username") String username,
                               @RequestParam("password") String password) {

        // Tìm user trong danh sách (giả lập hoặc DB)
        Account user = accountService.findById(username);

        // Kiểm tra 1: User không tồn tại
        if(user == null) {
            model.addAttribute("message", "Sai tên đăng nhập!");
            return "auth/login"; // Ở lại trang để nhập lại
        }

        // Kiểm tra 2: Sai mật khẩu
        if(!user.getPassword().equals(password)) {
            model.addAttribute("message", "Sai mật khẩu!");
            return "auth/login"; // Ở lại trang để nhập lại
        }

        // --- ĐĂNG NHẬP THÀNH CÔNG ---
        session.setAttribute("user", user);

        // Kiểm tra xem trước đó người dùng có định vào trang nào mà bị chặn không?
        String securityUri = (String) session.getAttribute("securityUri");

        if(securityUri != null && !securityUri.isEmpty()) {
            // Nếu có, xóa khỏi session cho sạch sẽ rồi chuyển hướng tới đó
            session.removeAttribute("securityUri");
            return "redirect:" + securityUri;
        }

        // Nếu không có trang chờ, chuyển hướng mặc định vào trang chủ Admin
        return "redirect:/admin/home/index";
    }

    // 3. Xử lý đăng xuất (Thêm cái này để test cho tiện)
    @GetMapping("/auth/logoff")
    public String logoff() {
        session.removeAttribute("user"); // Xóa user khỏi session
        session.removeAttribute("securityUri"); // Xóa các dữ liệu thừa
        return "redirect:/auth/login?message=Dang xuat thanh cong!";
    }
}