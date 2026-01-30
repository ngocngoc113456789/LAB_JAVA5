package com.example.LAB2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ResultController {

    @RequestMapping("/a") // [cite: 207]
    public String m1() {
        return "a"; // [cite: 210]
    }

    @RequestMapping("/b") // [cite: 211]
    public String m2(Model model) {
        model.addAttribute("message", "I come from b"); // [cite: 214]
        return "forward:/a"; // Chuyển về /a và hiển thị Model [cite: 236]
    }

    @RequestMapping("/c") // [cite: 216]
    public String m3(RedirectAttributes params) {
        params.addAttribute("message", "I come from c"); // [cite: 220]
        return "redirect:/a"; // Chuyển về /a qua URL params [cite: 237]
    }

    @RequestMapping("/d") // [cite: 222]
    @ResponseBody // Trả về chuỗi trực tiếp không qua view [cite: 238]
    public String m4() {
        return "I come from d"; // [cite: 227]
    }
}