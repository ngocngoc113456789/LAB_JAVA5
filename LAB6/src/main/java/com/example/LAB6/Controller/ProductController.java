package com.example.LAB6.Controller;

import com.example.LAB6.dao.ProductDAO;
import com.example.LAB6.model.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class ProductController {
    @Autowired
    ProductDAO dao;

    // === MỚI THÊM: Xử lý đường dẫn /product/index ===
    @RequestMapping("/product/index")
    public String index() {
        return "redirect:/product/search-and-page";
    }

    // Bài 3: Sắp xếp
    @RequestMapping("/product/sort")
    public String sort(Model model, @RequestParam("field") Optional<String> field) {
        Sort sort = Sort.by(Sort.Direction.DESC, field.orElse("price"));
        model.addAttribute("items", dao.findAll(sort));
        return "product/sort";
    }

    // Bài 4: Phân trang
    @RequestMapping("/product/page")
    public String paginate(Model model, @RequestParam("p") Optional<Integer> p) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        Page<Product> page = dao.findAll(pageable);
        model.addAttribute("page", page);
        return "product/page";
    }

    // Bài 5 (Mở rộng): Tìm kiếm và Phân trang
    @RequestMapping("/product/search-and-page")
    public String searchAndPage(Model model,
                                @RequestParam("keywords") Optional<String> kw,
                                @RequestParam("p") Optional<Integer> p,
                                HttpSession session) {
        String kwords = kw.orElse((String) session.getAttribute("keywords"));
        session.setAttribute("keywords", kwords);

        Pageable pageable = PageRequest.of(p.orElse(0), 5);

        // Nếu kwords null thì tìm tất cả
        Page<Product> page;
        if (kwords == null || kwords.isEmpty()) {
            page = dao.findAll(pageable);
        } else {
            page = dao.findAllByNameLike("%" + kwords + "%", pageable);
        }

        model.addAttribute("page", page);
        return "product/page";
    }
}