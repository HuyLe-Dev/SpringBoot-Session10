package com.example.session10.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
// CHÚ Ý: "USER" là từ khóa cấm (Reserved Keyword) trong Oracle DB.
// Bắt buộc phải đổi tên bảng thành "APP_USERS" hoặc tương tự.
@Table(name = "app_users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // Ví dụ: "ROLE_USER", "ROLE_ADMIN"

    private boolean enabled = true;
}
