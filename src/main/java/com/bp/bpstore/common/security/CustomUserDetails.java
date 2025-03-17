package com.bp.bpstore.common.security;

import com.bp.bpstore.domain.user.entity.UserEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final String userId;
    private final String userName;
    private final String password;
    private final String phoneNum;
    private final String email;
    private final String role;

    public CustomUserDetails(UserEntity user) {
        this.userId = user.getUserId();
        this.userName = user.getUserName();
        this.password = user.getPassword();
        this.phoneNum = user.getPhoneNum();
        this.email = user.getEmail();
        this.role = user.getRole();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> "ROLE_" + role);
    }

    @Override
    public String getPassword() { return password; }
    @Override
    public String getUsername() { return userId; }
    public String getUserName() { return userName; }
    public String getPhoneNum() { return phoneNum; }
    public String getEmail() { return email; }
    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }

}
