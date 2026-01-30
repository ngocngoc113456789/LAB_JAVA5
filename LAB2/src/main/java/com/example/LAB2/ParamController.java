package com.example.LAB2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class ParamController {
    @RequestMapping("/param/form")
    public String form() {
        return "form";
    }

    @PostMapping("/param/save/{x}")
    public String save(@PathVariable("x") String x, @RequestParam("y") String y, Model model) {
        model.addAttribute("x", x); // [cite: 110]
        model.addAttribute("y", y); // [cite: 110]
        return "form";
    }
}