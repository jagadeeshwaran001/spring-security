package com.example.security.controller;

import com.example.security.entity.AuRequest;
import com.example.security.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthApi {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/login")
    public String authenticate(@RequestBody final AuRequest auRequest) {
        //TODO
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(auRequest.getUserName(), auRequest.getPassword()));
            return jwtUtils.generateJwtToken(auRequest.getUserName());
//            return "jwt";
        } catch (Exception e) {
            throw e;
        }
    }
}
