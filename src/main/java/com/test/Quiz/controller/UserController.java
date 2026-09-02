package com.test.Quiz.controller;

import com.test.Quiz.model.Users;
import com.test.Quiz.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/saveUser")
    public Users saveUserDetails(@RequestBody Users users){
        return userService.saveUserDetails(users);
    }
}
