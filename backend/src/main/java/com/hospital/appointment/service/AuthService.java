package com.hospital.appointment.service;

import com.hospital.appointment.dto.LoginRequest;
import com.hospital.appointment.dto.LoginResponse;
import com.hospital.appointment.dto.RegisterRequest;
import com.hospital.appointment.entity.User;
import com.hospital.appointment.exception.BusinessException;
import com.hospital.appointment.repository.UserRepository;
import com.hospital.appointment.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public LoginResponse register(RegisterRequest req) {
        if ((req.getPhone() == null || req.getPhone().isBlank())
                && (req.getEmail() == null || req.getEmail().isBlank())) {
            throw new BusinessException("手机号或邮箱至少填写一项");
        }
        if (req.getPhone() != null && !req.getPhone().isBlank() && userRepository.existsByPhone(req.getPhone())) {
            throw new BusinessException("该手机号已注册");
        }
        if (req.getEmail() != null && !req.getEmail().isBlank() && userRepository.existsByEmail(req.getEmail())) {
            throw new BusinessException("该邮箱已注册");
        }
        User u = new User();
        u.setPhone(req.getPhone());
        u.setEmail(req.getEmail());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setNickname(req.getNickname() == null ? "新用户" : req.getNickname());
        u.setRole("PATIENT");
        userRepository.save(u);

        String token = jwtUtil.generate(u.getId(), u.getRole());
        return new LoginResponse(token, u.getId(), u.getNickname(), u.getRole());
    }

    public LoginResponse login(LoginRequest req) {
        User u = userRepository.findByPhone(req.getAccount())
                .or(() -> userRepository.findByEmail(req.getAccount()))
                .orElseThrow(() -> new BusinessException("账号不存在"));
        if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) {
            throw new BusinessException("密码错误");
        }
        String token = jwtUtil.generate(u.getId(), u.getRole());
        return new LoginResponse(token, u.getId(), u.getNickname(), u.getRole());
    }
}
