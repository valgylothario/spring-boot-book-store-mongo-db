package com.grow.book_store.service;

import com.grow.book_store.dto.UserInfoDto;
import com.grow.book_store.entity.UserInfo;
import com.grow.book_store.mapper.UserInfoMapper;
import com.grow.book_store.repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserInfoServiceImpl implements UserInfoService {
    private UserInfoRepository userInfoRepository;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserInfoServiceImpl(UserInfoRepository userInfoRepository, PasswordEncoder passwordEncoder) {
        this.userInfoRepository = userInfoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserInfoDto createUser(UserInfoDto userInfoDto) {
        UserInfo userInfo = UserInfoMapper.toEntity(userInfoDto);
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        this.userInfoRepository.save(userInfo);
        return UserInfoMapper.toDto(userInfo);
    }

    @Override
    public List<UserInfoDto> createAllUsers(List<UserInfoDto> usersInfoDto) {
        List<UserInfo> users = UserInfoMapper.toEntity(usersInfoDto);
        users = users.stream().map(u -> new UserInfo(u.getUserName(), passwordEncoder.encode(u.getPassword()), u.getRoles())).toList();
        this.userInfoRepository.saveAll(users);
        return UserInfoMapper.toDto(users);
    }
}
