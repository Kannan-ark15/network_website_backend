package com.network.auth.Service;

import com.network.auth.Repositroy.UserGroupRepository;
import com.network.auth.Repositroy.UserLoginRepository;
import com.network.auth.entity.UserGroups;
import com.network.auth.entity.UserLoginInformation;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;


import java.util.Optional;


@Service
public class AuthService implements UserDetailsService {
    @Autowired
    UserGroupRepository userGroupRepository;

    @Autowired
    UserLoginRepository userLoginRepository;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtService jwtService;

    @Autowired
    PasswordEncoder encoder;

    public String authenticate(UserGroups authRequest){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUserName(), authRequest.getPassword())
        );
        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(authRequest.getUserName());
        } else {
            throw new UsernameNotFoundException("Invalid user request!");
        }
    }

    public String addUser(UserGroups userinfo){
            userinfo.setPassword(encoder.encode(userinfo.getPassword()));
            userGroupRepository.save(userinfo);
            return "User added successfully!";
    }

    public String registerUser(UserLoginInformation userLoginInformation){
        userLoginRepository.save(userLoginInformation);
        return "Registered Sucessfully!";
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<UserGroups> userInfo = userGroupRepository.findByEmail(username);

        if (userInfo.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email: " + username);
        }

        UserGroups user = userInfo.get();
        return new User(user.getUserEmail(), user.getPassword(),user.getRoles());
    }
}
