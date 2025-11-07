package com.user.info.controller;
import com.user.info.service.UserInfoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/info/users")
public class UserInfoController {
    private final UserInfoService userInfoService;
    public UserInfoController (UserInfoService userInfoService) {
        this.userInfoService = userInfoService;
    }

    @GetMapping
    public String getAllUsers() {
        return userInfoService.getAllUsersFromUserDetails();
    }
}