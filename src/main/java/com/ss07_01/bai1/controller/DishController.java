package com.ss07_01.bai1.controller;

import com.ss07_01.bai1.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    //  CHỈ VIẾT 1 LẦN DUY NHẤT
    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    // API 1: Thêm
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    // API 2: Sửa
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    // API 3: Search
    @GetMapping("/search")
    public String showSearchPage() {
        return "dish-search";
    }
}
//
//
//PHẦN 1 – PHÂN TÍCH
// Lỗi của Fresher là gì?
//
//Bạn đang lặp lại đoạn này 3 lần:
//
//List<String> categories = Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
//model.addAttribute("categories", categories);
// Vi phạm nguyên tắc gì?
//
//         DRY – Don't Repeat Yourself
//
//Không được lặp lại code giống nhau nhiều lần
//
//⚠️ Rủi ro nếu có 20 trang
//
//Giả sử đổi:
//
//        "Topping" → "Ăn kèm"
//
//         Bạn phải sửa 20 chỗ
//
//➡ Dễ:
//
//Quên sửa
//Sai dữ liệu giữa các trang
//Bug rất khó tìm
// PHẦN 2 – SỬA BẰNG @ModelAttribute
// Ý tưởng
//Viết 1 hàm riêng
//Spring sẽ tự chạy trước mọi request
//Tự add vào Model