package com.example.LAB2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.Arrays;
import java.util.List;

@Controller
public class ProductController {

    @GetMapping("/product/form") // [cite: 137, 157]
    public String form(Model model) {
        Product p = new Product("iPhone 30", 5000.0); // [cite: 160, 161, 162]
        model.addAttribute("p", p); // [cite: 200]
        return "product/form"; // [cite: 140]
    }

    @PostMapping("/product/save") // [cite: 141, 165]
    public String save(@ModelAttribute("p") Product p) { // [cite: 200]
        // Dữ liệu p tự động nhận name và price từ form [cite: 146]
        return "product/form";
    }

    @ModelAttribute("items") // [cite: 200]
    public List<Product> getItems() {
        return Arrays.asList(
                new Product("Sản phẩm A", 1.0),
                new Product("Sản phẩm B", 12.0),
        new Product("Sản phẩm C", 14.0)
        ); // [cite: 172]
    }
}