package com.example.session10.service;

import org.springframework.stereotype.Service;

import com.example.session10.model.entity.Employee;

import java.util.Arrays;
import java.util.List;

@Service
public class EmployeeService {
    
    // Giả lập dữ liệu
    public List<Employee> getAllEmployees() {
        return Arrays.asList(
            new Employee(1L, "Nguyen Van A", 1000.0),
            new Employee(2L, "Tran Thi B", 1500.0),
            new Employee(3L, "Le Van C", 2000.0)
        );
    }
}
