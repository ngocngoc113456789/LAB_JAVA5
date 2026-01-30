package com.example.LAB8.interceptor;

import com.example.LAB8.model.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import java.util.Date;

@Component
public class LogInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Account user = (Account) request.getSession().getAttribute("user");
        if (user != null) {
            System.out.println("Log: " + request.getRequestURI() + " , Time: " + new Date() + ", User: " + user.getFullname());
        }
        return true;
    }
}