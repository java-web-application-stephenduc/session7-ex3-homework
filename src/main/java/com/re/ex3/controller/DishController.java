package com.re.ex3.controller;

import com.re.ex3.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {
    /*
     * ===Phần 1 ===
     * * 1. Vi phạm nguyên tắc DRY (Don't Repeat Yourself):
     * Việc lặp lại logic khởi tạo danh sách "categories" ở cả 3 phương thức là ví dụ điển hình của vi phạm DRY.
     * Trong kỹ nghệ phần mềm, mọi đơn vị tri thức (logic/dữ liệu) phải có một đại diện duy nhất, không mơ hồ
     * trong hệ thống.
     * * 2. Rủi ro về mặt bảo trì (Maintenance Risks):
     * - Khó thay đổi: Nếu nhà hàng muốn đổi tên nhóm "Món chính" thành "Món đặc biệt", bạn phải đi tìm và
     * sửa ở 20 địa điểm khác nhau. Chỉ cần quên một chỗ, hệ thống sẽ bị bất đồng bộ dữ liệu (Inconsistency).
     * - Dễ sai sót (Error-prone): Việc copy-paste code tạo ra nhiều code thừa (boilerplate code), làm loãng
     * logic nghiệp vụ chính của từng hàm (Add, Edit, Search), khiến việc đọc hiểu (readability) và Unit Test
     * trở nên khó khăn hơn.
     * - Khó mở rộng: Khi danh sách lấy từ Database thay vì fix cứng, bạn sẽ phải inject Service vào 20 hàm
     * khác nhau, gây ra sự cồng kềnh không cần thiết trong Controller.
     */


    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    @GetMapping("")
    public String index() {
        return "redirect:/merchant/dish/search";
    }

    // API 1: Mở form thêm mới - Code giờ đây cực kỳ gọn
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    // API 2: Mở form chỉnh sửa
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        // Chỉ tập trung vào logic lấy dữ liệu cụ thể của món ăn
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    // API 3: Mở trang tìm kiếm
    @GetMapping("/search")
    public String showSearchPage() {
        return "dish-search";
    }
}