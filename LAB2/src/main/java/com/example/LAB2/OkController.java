package com.example.LAB2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ctrl")
public class OkController {

    @RequestMapping("/ok")
    public String ok() {
        return "ok";
    }

    @PostMapping("/ok") // OK 1 gọi POST [cite: 57, 72]
    public String m1(Model model) {
        model.addAttribute("message", "Phương thức m1() được gọi");
        return "ok";
    }

    @GetMapping("/ok") // OK 2 gọi GET [cite: 59, 75]
    public String m2(Model model) {
        model.addAttribute("message", "Phương thức m2() được gọi");
        return "ok";
    }

    @PostMapping(value = "/ok", params = "x") // OK 3 gọi tham số x [cite: 60, 83]
    public String m3(Model model) {
        model.addAttribute("message", "Phương thức m3() được gọi");
        return "ok";
    }
}