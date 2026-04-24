package com.re.ex3.controller;

import com.re.ex3.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("")
public class RestaurantController {

    @ModelAttribute("restaurant")
    public RestaurantProfile addAttributes() {
        return new RestaurantProfile();
    }

    @GetMapping("/merchant/update-profile")
    public String showForm() {
        return "profile";
    }

    @PostMapping("/merchant/update-profile")
    public String updateProfile(@ModelAttribute("restaurant") RestaurantProfile restaurantProfile) {
        System.out.println("Name: " + restaurantProfile.getName());
        System.out.println("Active: " + restaurantProfile.isActive());
        return "redirect:/merchant/dish/";
    }
}

/*
 * === Phần 1 ===
 *
 * 1. Tại sao "Tên cửa hàng" bị null:
 * Nguyên nhân nằm ở sự không đồng nhất giữa việc khai báo Model và cách nhận dữ liệu tại Controller.
 * Trong hàm addAttributes(), bạn định nghĩa @ModelAttribute có tên là "restaurant". Tuy nhiên, tại
 * phương thức updateProfile(), tham số đầu vào RestaurantProfile lại thiếu annotation @ModelAttribute("restaurant").
 * Theo cơ chế mặc định của Spring MVC, nếu không được chỉ định rõ ràng để map với object có sẵn trong Model,
 * Spring sẽ khởi tạo một instance mới của RestaurantProfile bằng constructor mặc định. Do luồng dữ liệu
 * từ Form (với th:object="${restaurant}") và tham số nhận vào tại Controller không "gặp" nhau trên cùng
 * một tham chiếu đối tượng, dẫn đến việc dữ liệu không được đổ đầy vào các trường (field) và kết quả là bị null.
 *
 * 2. Tại sao checkbox "active" không hoạt động đúng:
 * Lỗi này xuất phát từ việc vi phạm quy tắc đặt tên Java Beans Convention trong quá trình Data Binding.
 * Spring MVC thực hiện binding dữ liệu dựa trên các phương thức Getter/Setter tương ứng với tên thuộc tính.
 * Trong Model (Java), bạn đặt tên thuộc tính là 'active' (đi kèm hàm isActive/setActive). Nhưng trong
 * file HTML (View), thẻ input lại sử dụng th:field="*{status}". Khi submit form, Spring sẽ tìm kiếm
 * phương thức setStatus() trong class RestaurantProfile để gán giá trị từ checkbox. Vì trong Model
 * hoàn toàn không tồn tại trường hay phương thức nào tên 'status', cơ chế Reflection của Spring không
 * thể tìm thấy mục tiêu để gán giá trị true/false, dẫn đến việc trạng thái "Mở cửa" luôn bị bỏ qua hoặc
 * gây lỗi logic khi lưu xuống Database.
 *
 *
 */
