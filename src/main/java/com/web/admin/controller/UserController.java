package com.web.admin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.admin.dto.common.UserDTO;
import com.web.admin.entity.User;
import com.web.admin.service.IUserService;
import com.web.admin.util.MapperUtils;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private IUserService userService;

    @PostMapping("/createOrUpdateUserDetails")
    public ResponseEntity<UserDTO> createOrUpdateUserDetails(@RequestBody UserDTO userDTO) {
        User entity = MapperUtils.toUserEntity(userDTO);
        User saved = userService.saveUser(entity);
        return ResponseEntity.ok(MapperUtils.toUserDTO(saved));
    }
}
