package com.web.admin.service;

import com.web.admin.entity.User;
import java.util.List;
import java.util.Optional;

public interface IUserService {
    User saveUser(User user);
    Optional<User> getUserById(Long id);
    List<User> getAllUsers();
    User updateUser(User user);
    void deleteUser(Long id);
    boolean isUserExistsByPhone(String nbPhone);
    Optional<User> getUserByPhone(String nbPhone);

    boolean isUserExistsByPhoneAndType(String nbPhone, String userType);
    Optional<User> getUserByPhoneAndType(String nbPhone, String userType);
}
