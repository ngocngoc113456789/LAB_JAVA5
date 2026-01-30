package com.example.LAB4;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class MainController {
    @RequestMapping("/staff/create/form")
    public String staffForm(Model model, @ModelAttribute("staff") Staff staff) {
        model.addAttribute("message", "Vui lòng nhập thông tin nhân viên!");
        return "staff-create";
    }

    @PostMapping("/staff/create/save")
    public String staffSave(Model model, @RequestPart("photo_file") MultipartFile photoFile,
                            @Valid @ModelAttribute("staff") Staff staff, Errors errors) {
        if(!photoFile.isEmpty()) staff.setPhoto(photoFile.getOriginalFilename());
        if (errors.hasErrors()) {
            model.addAttribute("message", "Vui lòng sửa các lỗi sau!");
        } else {
            model.addAttribute("message", "Dữ liệu đã nhập đúng!");
        }
        return "staff-create";
    }

    @RequestMapping("/home/index")
    public String index() { return "home"; }

    @RequestMapping("/home/about")
    public String about() { return "about"; }
}