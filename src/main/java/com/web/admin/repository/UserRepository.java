package com.web.admin.repository;

import com.web.admin.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Additional query methods if needed
    Optional<User> findByNbPhone(String nbPhone);
    Optional<User> findByNbPhoneAndNmUserType(String nbPhone, String nmUserType);
}
