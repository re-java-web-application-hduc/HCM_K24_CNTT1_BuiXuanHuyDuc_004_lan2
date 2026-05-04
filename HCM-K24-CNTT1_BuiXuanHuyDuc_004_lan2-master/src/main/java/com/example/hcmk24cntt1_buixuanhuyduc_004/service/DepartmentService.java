package com.example.hcmk24cntt1_buixuanhuyduc_004.service;

import com.example.hcmk24cntt1_buituangiang_004.model.Department;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class DepartmentService {
    private final Map<Long, Department> departments = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public DepartmentService() {
        // Khởi tạo 2 phòng mẫu
        save(new Department(null, "Phòng Nhân sự", "HR001", "Nguyễn Văn A", 10, 500000000.0, "Mô tả 1"));
        save(new Department(null, "Phòng Kỹ thuật", "TECH02", "Trần Thị B", 25, 2000000000.0, "Mô tả 2"));
    }

    public List<Department> findAll() {
        return new ArrayList<>(departments.values());
    }

    public List<Department> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }
        String lowerKeyword = keyword.toLowerCase();
        return departments.values().stream()
                .filter(d -> d.getDepartmentName().toLowerCase().contains(lowerKeyword) ||
                             d.getDepartmentCode().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    public Department findById(Long id) {
        return (id != null) ? departments.get(id) : null;
    }

    public void save(Department department) {
        if (department.getId() == null) {
            department.setId(idCounter.getAndIncrement());
        }
        departments.put(department.getId(), department);
    }

    public void delete(Long id) {
        if (id != null) {
            departments.remove(id);
        }
    }

    public boolean isDepartmentNameExists(String name, Long id) {
        return departments.values().stream()
                .anyMatch(d -> d.getDepartmentName().equalsIgnoreCase(name) && (id == null || !d.getId().equals(id)));
    }

    public boolean isDepartmentCodeExists(String code, Long id) {
        return departments.values().stream()
                .anyMatch(d -> d.getDepartmentCode().equalsIgnoreCase(code) && (id == null || !d.getId().equals(id)));
    }
}
