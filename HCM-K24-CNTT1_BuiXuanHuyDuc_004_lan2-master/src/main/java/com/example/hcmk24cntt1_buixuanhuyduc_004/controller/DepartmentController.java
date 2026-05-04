package com.example.hcmk24cntt1_buixuanhuyduc_004.controller;

import com.example.hcmk24cntt1_buituangiang_004.model.Department;
import com.example.hcmk24cntt1_buituangiang_004.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // Danh sách
    @GetMapping("")
    public String listDepartments(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("departments", departmentService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "department-list";
    }

    // Form thêm
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("department", new Department());
        model.addAttribute("pageTitle", "Thêm mới phòng ban");
        return "department-form";
    }

    // Form sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Department department = departmentService.findById(id);
        if (department == null) {
            return "redirect:/departments";
        }
        model.addAttribute("department", department);
        model.addAttribute("pageTitle", "Cập nhật phòng ban");
        return "department-form";
    }

    // Lưu (Thêm/Sửa)
    @PostMapping("/save")
    public String saveDepartment(@Valid @ModelAttribute("department") Department department, 
                                 BindingResult result, 
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        
        if (departmentService.isDepartmentNameExists(department.getDepartmentName(), department.getId())) {
            result.rejectValue("departmentName", "error.department", "Tên phòng ban đã tồn tại");
        }
        if (departmentService.isDepartmentCodeExists(department.getDepartmentCode(), department.getId())) {
            result.rejectValue("departmentCode", "error.department", "Mã phòng ban đã tồn tại");
        }

        if (result.hasErrors()) {
            model.addAttribute("pageTitle", department.getId() == null ? "Thêm mới phòng ban" : "Cập nhật phòng ban");
            return "department-form";
        }

        departmentService.save(department);
        redirectAttributes.addFlashAttribute("successMsg", "Đã lưu thông tin phòng ban!");
        return "redirect:/departments";
    }

    // Xóa
    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        departmentService.delete(id);
        redirectAttributes.addFlashAttribute("successMsg", "Đã xóa phòng ban thành công!");
        return "redirect:/departments";
    }
}
