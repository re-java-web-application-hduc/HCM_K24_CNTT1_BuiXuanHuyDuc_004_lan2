package com.example.hcmk24cntt1_buixuanhuyduc_004.model;

import jakarta.validation.constraints.*;

public class Department {
    private Long id;

    @NotBlank(message = "Tên phòng ban không được để trống")
    @Size(min = 5, max = 100, message = "Tên phòng ban phải từ 5 đến 100 ký tự")
    private String departmentName;

    @NotBlank(message = "Mã phòng ban không được để trống")
    @Size(min = 3, max = 10, message = "Mã phòng ban phải từ 3 đến 10 ký tự")
    @Pattern(regexp = "^[A-Z0-9]+$", message = "Mã phòng ban chỉ được chứa chữ in hoa và số")
    private String departmentCode;

    @NotBlank(message = "Tên trưởng phòng không được để trống")
    @Size(min = 5, max = 100, message = "Tên trưởng phòng phải từ 5 đến 100 ký tự")
    private String managerName;

    @NotNull(message = "Số lượng nhân viên không được để trống")
    @Min(value = 0, message = "Số lượng nhân viên phải >= 0")
    @Max(value = 500, message = "Số lượng nhân viên phải <= 500")
    private Integer employeeCount;

    @NotNull(message = "Ngân sách không được để trống")
    @Min(value = 0, message = "Ngân sách phải >= 0")
    @Max(value = 10000000000L, message = "Ngân sách tối đa 10,000,000,000 VNĐ")
    private Double budget;

    @Size(max = 500, message = "Mô tả tối đa 500 ký tự")
    private String description;

    public Department() {}

    public Department(Long id, String departmentName, String departmentCode, String managerName, Integer employeeCount, Double budget, String description) {
        this.id = id;
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
        this.managerName = managerName;
        this.employeeCount = employeeCount;
        this.budget = budget;
        this.description = description;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getDepartmentCode() { return departmentCode; }
    public void setDepartmentCode(String departmentCode) { this.departmentCode = departmentCode; }

    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }

    public Integer getEmployeeCount() { return employeeCount; }
    public void setEmployeeCount(Integer employeeCount) { this.employeeCount = employeeCount; }

    public Double getBudget() { return budget; }
    public void setBudget(Double budget) { this.budget = budget; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
