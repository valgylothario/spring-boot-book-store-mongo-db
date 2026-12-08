package com.grow.book_store.service;

import com.grow.book_store.dto.UserInfoDto;

import java.util.List;

public interface UserInfoService {
    public UserInfoDto createUser(UserInfoDto userInfoDto);

    public List<UserInfoDto> createAllUsers(List<UserInfoDto> usersInfoDto);

    public String getUserInfo(UserInfoDto userInfoDto);
}
