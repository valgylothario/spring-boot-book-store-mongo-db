package com.grow.book_store.service;

import com.grow.book_store.dto.UserInfoDto;
import com.grow.book_store.entity.UserInfo;
import com.grow.book_store.mapper.UserInfoMapper;
import com.grow.book_store.repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserInfoServiceImpl implements UserInfoService {
    private final UserInfoRepository userInfoRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    @Autowired
    public UserInfoServiceImpl(UserInfoRepository userInfoRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JWTService jwtService) {
        this.userInfoRepository = userInfoRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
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

    @Override
    public String getUserInfo(UserInfoDto userInfoDto) {
        Authentication authentication = this.authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                userInfoDto.userName(), userInfoDto.password()
        ));
        if (authentication.isAuthenticated())
            return this.jwtService.generateToken(userInfoDto.userName());

        return "Failure";
    }
}
