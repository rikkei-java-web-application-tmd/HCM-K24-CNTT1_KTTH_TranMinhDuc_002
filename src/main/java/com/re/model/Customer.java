package com.re.model;

import jakarta.validation.constraints.*;

public class Customer {
    private Long id;

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên phải từ 5 đến 100 ký tự")
    private String fullName;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^(0\\d{9,10}$)", message = "SDT phải bắt đầu bằng 0 hoặc +84 và có 10-11 chữ số")
    private String phone;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @Size(max = 200, message = "Địa chỉ không được vượt quá 200 ký tự")
    private String address;

    @NotBlank(message = "Loại khách hàng không được để trống")
    @Pattern(regexp = "^(Thường|Bạc|Vàng|Bạch kim)$", message = "Chỉ nhận: Thường, Bạc, Vàng, Bạch kim")
    private String customerType;

    @NotNull(message = "Điểm tích lũy không được để trống")
    @Min(value = 0, message = "Điểm tích lũy phải lớn hơn hoặc bằng 0")
    @Max(value = 10000, message = "Điểm tích lũy phải nhỏ hơn hoặc bằng 10000")
    private Integer loyaltyPoints;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPhone() {return phone; }
    public void setPhone(String phone){ this.phone = phone;}

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = this.address; }

    public String getCustomerType() { return customerType; }
    public void setCustomerType(String customerType) { this.customerType = customerType; }

    public Integer getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(Integer loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
}