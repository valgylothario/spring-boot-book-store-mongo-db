package com.grow.book_store.mapper;

import com.grow.book_store.dto.UserInfoDto;
import com.grow.book_store.entity.UserInfo;

import java.util.List;

public class UserInfoMapper {

    public static UserInfoDto toDto(UserInfo userInfo) {
        return new UserInfoDto(userInfo.getUserName(), userInfo.getPassword(), userInfo.getRoles());
    }

    public static UserInfo toEntity(UserInfoDto userInfo) {
        return new UserInfo(userInfo.userName(), userInfo.password(), userInfo.roles());
    }

    public static List<UserInfoDto> toDto(List<UserInfo> usersInfo) {
        return usersInfo.stream().map(user -> toDto(user)).toList();
    }

    public static List<UserInfo> toEntity(List<UserInfoDto> usersInfo) {
        return usersInfo.stream().map(user -> toEntity(user)).toList();
    }
}
