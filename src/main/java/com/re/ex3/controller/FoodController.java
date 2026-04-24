package com.re.ex3.controller;

import com.re.ex3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {


    private static List<Food> foodList = new ArrayList<>();
    private final String UPLOAD_PATH = "C:/RikkeiFood_Temp/";

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }

    @GetMapping("")
    public String index() {
        return "redirect:/merchant/food/add";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @PostMapping("/add")
    public String handleAddFood(@ModelAttribute("food") Food food,
                                @RequestParam("image") MultipartFile file,
                                Model model) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng đính kèm ảnh món ăn!");
            return "food-add";
        }

        String fileName = file.getOriginalFilename();
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        List<String> allowedExtensions = Arrays.asList("jpg", "png", "jpeg");

        if (!allowedExtensions.contains(extension)) {
            model.addAttribute("error", "Định dạng file không hợp lệ! Chỉ chấp nhận JPG, PNG.");
            return "food-add";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá tiền không được là số âm!");
            return "food-add";
        }

        try {
            File uploadDir = new File(UPLOAD_PATH);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            File destination = new File(UPLOAD_PATH + fileName);
            file.transferTo(destination);

            food.setImageUrl(fileName);
            foodList.add(food);

            System.out.println("=== THÊM MÓN ĂN THÀNH CÔNG ===");
            System.out.println("Tên món: " + food.getName());
            System.out.println("Giá: " + food.getPrice());
            System.out.println("Ảnh lưu tại: " + destination.getAbsolutePath());
            System.out.println("Tổng số món hiện có: " + foodList.size());
            System.out.println("==============================");

        } catch (IOException e) {
            model.addAttribute("error", "Lỗi trong quá trình lưu file: " + e.getMessage());
            return "food-add";
        }

        return "redirect:/merchant/food/success";
    }

    @GetMapping("/success")
    public String showSuccess() {
        return "success";
    }
}