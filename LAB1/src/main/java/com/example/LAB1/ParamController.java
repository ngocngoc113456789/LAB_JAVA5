package com.example.LAB1;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ParamController {
    @Autowired
    HttpServletRequest request; // Sử dụng HttpServletRequest theo yêu cầu [cite: 8, 36]

    @RequestMapping("/hcn/form")
    public String hcnForm() {
        return "hcn";
    }

    @RequestMapping("/hcn/tinh")
    public String tinhHCN(Model model) {
        // Đọc giá trị từ form [cite: 36, 39]
        try {
            String s1 = request.getParameter("dai");
            String s2 = request.getParameter("rong");
            String s3= request.getParameter("cao");
            double dai = Double.parseDouble(s1);
            double rong = Double.parseDouble(s2);
            double cao = Double.parseDouble(s3);

            // Tính toán diện tích và chu vi [cite: 39]
            double dienTich = dai * rong;
            double chuVi = (dai + rong) * 2;
            double theTich = dai *rong *cao;
            // Chia sẻ dữ liệu với view qua Model [cite: 37]
            model.addAttribute("dienTich", dienTich);
            model.addAttribute("chuVi", chuVi);
            model.addAttribute("theTich", theTich);
        } catch (Exception e) {
            model.addAttribute("message", "Vui lòng nhập số hợp lệ!");
        }

        return "hcn";
    }
}