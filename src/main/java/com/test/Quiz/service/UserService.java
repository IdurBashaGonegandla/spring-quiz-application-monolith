package com.test.Quiz.service;

import com.test.Quiz.dao.UserRepo;
import com.test.Quiz.model.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public Users saveUserDetails(Users users) {

       return userRepo.save(users);

    }
}
