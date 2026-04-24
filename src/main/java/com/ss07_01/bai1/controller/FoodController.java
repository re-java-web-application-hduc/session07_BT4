package com.ss07_01.bai1.controller;



import com.ss07_01.bai1.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();

    // 👉 Thêm món
    @PostMapping("/add")
    public String addFood(
            @RequestParam String name,
            @RequestParam String category,
            @RequestParam double price,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes
    ) {

        //  validate
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Chưa chọn ảnh!");
            return "redirect:/food/add-form";
        }

        if (price < 0) {
            redirectAttributes.addFlashAttribute("error", "Giá không hợp lệ!");
            return "redirect:/food/add-form";
        }

        //  check định dạng
        String originalName = file.getOriginalFilename();
        if (originalName == null ||
                !(originalName.endsWith(".jpg") ||
                        originalName.endsWith(".png") ||
                        originalName.endsWith(".jpeg"))) {

            redirectAttributes.addFlashAttribute("error", "File không hợp lệ!");
            return "redirect:/food/add-form";
        }

        //  tạo tên file unique (UUID)
        String uniqueName = UUID.randomUUID() + "_" + originalName;

        String uploadDir = "C:/RikkeiFood_Temp/";
        File saveFile = new File(uploadDir + uniqueName);

        try {
            file.transferTo(saveFile);
        } catch (IOException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi lưu file!");
            return "redirect:/food/add-form";
        }

        //  tạo object
        Food food = new Food(name, category, price, saveFile.getAbsolutePath());

        foodList.add(food);

        //  truyền dữ liệu sang trang detail
        redirectAttributes.addFlashAttribute("food", food);
        redirectAttributes.addFlashAttribute("message", "Thêm thành công!");

        return "redirect:/food/detail";
    }

    //  Trang detail
    @GetMapping("/detail")
    public String showDetail() {
        return "food-detail";
    }
}