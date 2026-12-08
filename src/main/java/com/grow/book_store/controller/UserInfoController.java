package com.grow.book_store.controller;

import com.grow.book_store.dto.UserInfoDto;
import com.grow.book_store.service.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user-info")
public class UserInfoController {
    private final UserInfoService userInfoService;

    @Autowired
    UserInfoController(UserInfoService userInfoService) {
        this.userInfoService = userInfoService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserInfoDto> createUserInfo(@RequestBody UserInfoDto userInfoDto) {
        UserInfoDto userInfoDtoResponse = userInfoService.createUser(userInfoDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userInfoDtoResponse);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<UserInfoDto>> createAllUserInfo(@RequestBody List<UserInfoDto> userInfoDto) {
        List<UserInfoDto> usersInfoResponse = userInfoService.createAllUsers(userInfoDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(usersInfoResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<String> getUserInfo(@RequestBody UserInfoDto userInfoDto) {
        return ResponseEntity.ok(this.userInfoService.getUserInfo(userInfoDto));
    }
}
