package com.web.admin.dto.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestDTO {
    private String nbPhone;
    private String otp;
    private String application;
    private boolean privacy;
    private String userType;
}
