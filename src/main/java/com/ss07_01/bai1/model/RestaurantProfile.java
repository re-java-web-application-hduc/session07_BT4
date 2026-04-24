package com.ss07_01.bai1.model;

public class RestaurantProfile {
    private String name;
    private String phone;
    private boolean active;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}

//
//PHẦN 1 – PHÂN TÍCH LOGIC
// 1. Tại sao Tên cửa hàng bị null?
//POJO:
//private String name;
//HTML hiện tại:
//<input type="text" name="restaurantName" />
//
//         Lỗi:
//
//Spring Data Binding map theo tên field
//Nhưng:
//restaurantName ≠ name
//
//➡ Kết quả:
//
//Không bind được
//profile.getName() → null
//         2. Tại sao checkbox active bị sai?
//HTML hiện tại:
//<input type="checkbox" name="active" value="MỞ_CỬA" />
//POJO:
//private boolean active;
//
// Có 2 lỗi:
//
//         Lỗi 1: Sai kiểu dữ liệu
//Checkbox gửi:
//active = "MỞ_CỬA"
//Nhưng backend cần:
//        true / false
//
//        ➡ Không convert chuẩn → sai logic
//
// Lỗi 2: Checkbox không gửi khi bỏ tick
//Checked → gửi active=MỞ_CỬA
//Unchecked → KHÔNG gửi gì
//
//➡ Backend:
//
//Không nhận param → giữ giá trị mặc định hoặc sai