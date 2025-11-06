package com.network.auth.controller;

import com.network.auth.Service.AuthService;
import com.network.auth.entity.UserGroups;
import com.network.auth.entity.UserLoginInformation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class Authcontroller {
    @Autowired
    AuthService authService;

    @RequestMapping(value = "/addNewUser",method=RequestMethod.POST,consumes = MediaType.APPLICATION_JSON_VALUE)
    public String createAccount(@RequestBody UserGroups userinfo){
        return authService.addUser(userinfo);
    }



    @RequestMapping(value = "/generateToken",method=RequestMethod.POST,consumes = MediaType.APPLICATION_JSON_VALUE)
    public String authenticateAndGetToken(@RequestBody UserGroups authRequest) {
        return authService.authenticate(authRequest);
    }

    @PostMapping("/register")
    public String register(@RequestBody UserLoginInformation userLoginInformation) {
        return authService.registerUser(userLoginInformation);
    }
}
