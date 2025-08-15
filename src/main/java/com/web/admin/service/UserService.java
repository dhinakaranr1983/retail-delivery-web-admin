package com.web.admin.service;

import com.web.admin.entity.User;
import com.web.admin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public boolean isUserExistsByPhone(String nbPhone) {
        return userRepository.findByNbPhone(nbPhone).isPresent();
    }

    @Override
    public Optional<User> getUserByPhone(String nbPhone) {
        return userRepository.findByNbPhone(nbPhone);
    }

    @Override
    public boolean isUserExistsByPhoneAndType(String nbPhone, String userType) {
        return userRepository.findByNbPhoneAndNmUserType(nbPhone, userType).isPresent();
    }

    @Override
    public Optional<User> getUserByPhoneAndType(String nbPhone, String userType) {
        return userRepository.findByNbPhoneAndNmUserType(nbPhone, userType);
    }
}
