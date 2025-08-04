package com.anas.SpringSecurity.service;

import com.anas.SpringSecurity.Repository.UserRepo;
import com.anas.SpringSecurity.model.UserPrincipal;
import com.anas.SpringSecurity.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthenticateService implements UserDetailsService {

    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=repo.findByUsername(username);
        if(user == null){
            System.out.println("userNotFound");
            throw new UsernameNotFoundException("User 404");

        }
        return new UserPrincipal(user);
    }
}
