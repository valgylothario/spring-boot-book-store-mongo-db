package com.grow.book_store.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface JWTService {
    public String generateToken(String userName);

    public String extractUserName(String jwtToken);

    public boolean validateToken(String jwtToken, UserDetails userDetails);
}
