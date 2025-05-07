package com.bp.bpstore.common.security;

import com.bp.bpstore.domain.user.entity.UserEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final String userId;
    private final String userName;
    private final String userPw;
    private final Integer userDeptId;
    private final String hpTelNum;
    private final String emailAddress;
    private final String userLevel;

    public CustomUserDetails(UserEntity user) {
        this.userId = user.getUserId();
        this.userName = user.getUserName();
        this.userPw = user.getUserPw();
        this.userDeptId = user.getUserDeptId();
        this.hpTelNum = user.getHpTelNum();
        this.emailAddress = user.getEmailAddress();
        this.userLevel = user.getUserLevel();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> "ROLE_" + userLevel);
    }

    @Override
    public String getPassword() { return userPw; }
    @Override
    public String getUsername() { return userId; }
    public String getUserName() { return userName; }
    public Integer getUserDeptId() { return userDeptId; }
    public String getHpTelNum() { return hpTelNum; }
    public String getEmailAddress() { return emailAddress; }
    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }

}
