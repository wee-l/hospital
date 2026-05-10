package com.hospital.appointment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PatientRequest {
    @NotBlank(message = "姓名不能为空")
    private String name;
    @NotBlank(message = "身份证号不能为空")
    private String idCard;
    @NotBlank(message = "手机号不能为空")
    private String phone;
    private String gender;
}
