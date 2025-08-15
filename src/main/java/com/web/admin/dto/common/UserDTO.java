package com.web.admin.dto.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private Long idUser;
    private String nmFirst;
    private String nmLast;
    private String idEmail;
    private String nbPhone;
    private String userType;
    private String role;
    private String adWork;
    private String adHome;
    private String adOther;
    private Boolean flActive;
    private LocalDateTime dtCreated;
    private LocalDateTime dtUpdated;
}
