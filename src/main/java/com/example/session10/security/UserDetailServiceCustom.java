package com.example.session10.security;

import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.session10.model.entity.User;
import com.example.session10.repository.UserRepository;

@Service
public class UserDetailServiceCustom implements UserDetailsService {
    private final UserRepository userRepository;

    public UserDetailServiceCustom(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Tìm User dưới Database thông qua Repository
        // Sử dụng .orElseThrow() của Java 8+ để code ngắn gọn và chuẩn xác
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Tài khoản không tồn tại: " + username));

        // 2. Xử lý Phân quyền (Roles)
        // Spring Security yêu cầu quyền phải là một Object (GrantedAuthority), không phải String.
        // Chuẩn quy ước (Convention) của Spring là các Role nên bắt đầu bằng "ROLE_"
        String roleName = user.getRole();
        if (!roleName.startsWith("ROLE_")) {
            roleName = "ROLE_" + roleName;
        }
        GrantedAuthority authority = new SimpleGrantedAuthority(roleName);

        // 3. Đóng gói vào "Adapter" UserPrincipal và trả về cho Spring Security
        // Vì user hiện tại chỉ có 1 quyền (String role), ta dùng Collections.singletonList()
        return new UserPrincipal(user, Collections.singletonList(authority));
    }
}
