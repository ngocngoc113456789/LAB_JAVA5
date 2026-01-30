package com.example.LAB8.interceptor;

import com.example.LAB8.model.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        String uri = request.getRequestURI();

        Account user = (Account) session.getAttribute("user");

        // Chưa đăng nhập
        if(user == null) {
            session.setAttribute("securityUri", uri);
            response.sendRedirect("/auth/login?message=Vui long dang nhap!");
            return false;
        }

        // Đăng nhập rồi nhưng không phải admin mà cố vào trang admin
        if(uri.startsWith("/admin") && !user.isAdmin()) {
            response.sendRedirect("/auth/login?message=Ban khong co quyen truy cap!");
            return false;
        }

        return true;
    }
}