package com.example.session10.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.session10.exception.DuplicateResourceException;
import com.example.session10.exception.InvalidCredentialsException;
import com.example.session10.model.dto.LoginRequest;
import com.example.session10.model.dto.RegisterRequest;
import com.example.session10.model.entity.User;
import com.example.session10.repository.UserRepository;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    @Transactional
    public String register(RegisterRequest registerRequest) {
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new DuplicateResourceException("Username '" + registerRequest.getUsername() + "' đã được sử dụng!");
        }

        User newUser = new User();

        newUser.setUsername(registerRequest.getUsername());

        String hashedPassword = passwordEncoder.encode(registerRequest.getPassword());
        newUser.setPassword(hashedPassword);

        newUser.setRole("USER");
        newUser.setEnabled(true);
        userRepository.save(newUser);

        return "Dang ky tai khoan thanh cong";
    }

    public String login(LoginRequest request) {
        try {
            // 1. Giao phó cho (AuthenticationManager) kiểm tra
            // Nó sẽ tự động gọi UserDetailsService và PasswordEncoder ở hậu trường
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

            // 2. Nếu code chạy đến đây -> Đăng nhập thành công.
            // Lưu trạng thái đăng nhập vào Context của Spring (giống lưu Session)
            SecurityContextHolder.getContext().setAuthentication(authentication);

            return "Đăng nhập thành công! Xin chào: " + authentication.getName();

        } catch (BadCredentialsException e) {
            // 3. Nếu sai tài khoản/mật khẩu, Spring ném lỗi BadCredentialsException
            // Bắt lại và ném ra Custom Exception để trả về mã 400
            throw new InvalidCredentialsException("username or password incorrect");
        }
    }
}
