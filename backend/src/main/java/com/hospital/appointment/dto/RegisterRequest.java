package com.hospital.appointment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {
    private String phone;
    private String email;
    @NotBlank(message = "密码不能为空")
    private String password;
    private String nickname;
}
