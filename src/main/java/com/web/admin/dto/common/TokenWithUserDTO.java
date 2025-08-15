package com.web.admin.dto.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TokenWithUserDTO {
    private UserDTO user;
    private String token;
    private String refreshToken;
    private Timestamp tokenExpiry;
    private Long idUser;
}
