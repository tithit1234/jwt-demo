package com.example.jwt_demo.controller;

import com.example.jwt_demo.util.JwtUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/hello")
    public String hello(@RequestHeader("Authorization") String token) {
        String jwt = token.substring(7); // remove "Bearer "
        JwtUtil.validateToken(jwt); // throws if invalid
        return "Hello, secured world!";
    }
}
