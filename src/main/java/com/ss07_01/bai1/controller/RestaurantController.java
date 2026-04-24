package com.ss07_01.bai1.controller;



import com.ss07_01.bai1.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/merchant")
public class RestaurantController {

    // 👉 Hiển thị form
    @GetMapping("/profile")
    public String showForm(Model model) {

        // tạo object rỗng để bind form
        model.addAttribute("restaurantProfile", new RestaurantProfile());

        return "profile"; // templates/profile.html
    }

    // 👉 Nhận dữ liệu từ form
    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute RestaurantProfile profile, Model model) {

        // test xem có nhận được không
        System.out.println("Tên: " + profile.getName());
        System.out.println("Phone: " + profile.getPhone());
        System.out.println("Active: " + profile.isActive());

        // giả lập lưu DB (bài này chưa cần repository)
        model.addAttribute("message", "Cập nhật thành công!");

        return "profile"; // quay lại form
    }
}
