package com.videohosting.service;

import com.videohosting.client.UserApiClient;
import com.videohosting.dto.UserDto;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserApiClient userApiClient;

    public CustomUserDetailsService(UserApiClient userApiClient) {
        this.userApiClient = userApiClient;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDto user = userApiClient.getByUsername(username);
        
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        
        String roleName = (user.getRoleName() != null && !user.getRoleName().isEmpty()) 
                          ? user.getRoleName() : "USER";
        
        return new User(
            user.getUsername(),
            user.getPasswordHash(),
            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + roleName))
        );
    }
}