package com.anas.SpringSecurity.StudentController;

import com.anas.SpringSecurity.config.SecurityConfig;
import com.anas.SpringSecurity.model.User;
import com.anas.SpringSecurity.service.JWTService;
import com.anas.SpringSecurity.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private JWTService jwtService;
    @Autowired
    private userService serv;
    @Autowired
    private AuthenticationManager manager;
    @PostMapping("/register")
    public User register(@RequestBody User user){
        return serv.saveUser(user);
    }


    @PostMapping("/login")
    public String login(@RequestBody User user){
        Authentication authentication= manager.
                authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if(authentication.isAuthenticated()) return jwtService.generateToken(user.getUsername());
        else return "login failed";

    }
}
