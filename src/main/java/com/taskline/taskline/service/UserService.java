package com.taskline.taskline.service;

import com.taskline.taskline.entity.User;
import com.taskline.taskline.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    //로그인 HTML 연결
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean login(String id, String password) {

        User user = userRepository.findByLoginId(id);

        if (user == null) {
            return false;
        }
        return user.getPassword().equals(password);
    }

    //회원 가입 연결(HTML)
    public boolean signup(
            String loginId,
            String password,
            String email,
            String name) {
        User existUser = userRepository.findByLoginId(loginId);
        User existEmail = userRepository.findByEmail(email);

        if(existUser != null) { return false; }
        if(existEmail != null) { return false; }

        User user = new User();

        user.setLoginId(loginId);
        user.setPassword(password);
        user.setEmail(email);
        user.setName(name);
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        return true;
    }

//    public void signup(String loginId,
//                       String password,
//                       String email,
//                       String name) {
//
//        User user = new User();
//
//        user.setLoginId(loginId);
//        user.setPassword(password);
//        user.setEmail(email);
//        user.setName(name);
//
//        userRepository.save(user);
//    }
}
