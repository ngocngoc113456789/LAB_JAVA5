package com.example.LAB3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
public class StaffController {

    @RequestMapping("/staff/detail")
    public String detail(Model model) {
        Staff staff = Staff.builder()
                .id("user@gmail.com")
                .fullname("nguyễn văn user")
                .photo("https://reqres.in/img/faces/7-image.jpg") // <--- Dùng link ảnh online
                .level(2)
                .build();
        model.addAttribute("staff", staff);
        return "demo/staff-detail";
    }

    @RequestMapping("/staff/list")
    public String list(Model model) {
        List<Staff> list = List.of(
                // Sửa hết phần photo thành link online
                Staff.builder().id("u1").fullname("nguyễn văn user1").photo("https://reqres.in/img/faces/1-image.jpg").salary(15000.0).build(),
                Staff.builder().id("u2").fullname("nguyễn văn user2").photo("https://reqres.in/img/faces/2-image.jpg").salary(18000.0).build(),
                Staff.builder().id("u3").fullname("nguyễn văn user3").photo("https://reqres.in/img/faces/3-image.jpg").salary(12000.0).build(),
                Staff.builder().id("u4").fullname("nguyễn văn user4").photo("https://reqres.in/img/faces/4-image.jpg").salary(25000.0).build(),
                Staff.builder().id("u5").fullname("nguyễn văn user5").photo("https://reqres.in/img/faces/5-image.jpg").salary(22000.0).build(),
                Staff.builder().id("u6").fullname("nguyễn văn user6").photo("https://reqres.in/img/faces/6-image.jpg").salary(30000.0).build()
        );
        model.addAttribute("list", list);
        return "demo/staff-list";
    }
}