package com.example.hotelbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.hotelbooking.model.*;
import com.example.hotelbooking.dao.*;
@Service
public class UserService {

	@Autowired
	UserRepo r;
    public User register(String username, String password) {//sabari,sabari
        if (r.findByUsername(username) != null) {
            throw new RuntimeException("Username already taken");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        return r.save(user);
    }

    public User login(String username, String password) {
        User user = r.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        throw new RuntimeException("Invalid credentials");
    }

    public User get(Long id) {
        return r.findById(id).orElseThrow();
    }
    
	
	
}
