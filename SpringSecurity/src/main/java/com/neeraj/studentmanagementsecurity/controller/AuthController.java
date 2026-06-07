package com.neeraj.studentmanagementsecurity.controller;

import com.neeraj.studentmanagementsecurity.model.User;
import com.neeraj.studentmanagementsecurity.service.UserService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;
    @GetMapping("/home")
    public String home(HttpSession httpSession){
        return "hello welcome to String Security : "+httpSession.getId();
    }
    @PostMapping("/register")
    public User register(@RequestBody User user)
    {
        return userService.registerUser(user);
    }
}
