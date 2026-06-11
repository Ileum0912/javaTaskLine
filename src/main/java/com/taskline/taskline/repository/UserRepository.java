package com.taskline.taskline.repository;

import com.taskline.taskline.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByLoginId(String loginId);

    User findByEmail(String email);
}