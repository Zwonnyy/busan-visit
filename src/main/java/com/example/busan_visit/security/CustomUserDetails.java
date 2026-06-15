package com.example.busan_visit.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import java.util.Collection;

public class CustomUserDetails extends User {

    private final String nickname;
    private final Integer userId;

    public CustomUserDetails(String username, String password,
                             Collection<? extends GrantedAuthority> authorities,
                             String nickname, Integer userId) {
        super(username, password, authorities);
        this.nickname = nickname;
        this.userId = userId;
    }

    public String getNickname() { return nickname; }
    public Integer getUserId()  { return userId; }
}
