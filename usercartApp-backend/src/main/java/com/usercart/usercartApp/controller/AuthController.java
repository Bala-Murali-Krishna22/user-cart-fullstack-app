package com.usercart.usercartApp.controller;

import com.usercart.usercartApp.dto.UserDTO;
import com.usercart.usercartApp.dto.UserLoginDto;
import com.usercart.usercartApp.service.AuthService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody UserDTO dto){
        return authService.register(dto);
    }//

    @PostMapping("/login")
    public String login(@RequestBody UserLoginDto login){
        return authService.login(login.getEmail(), login.getPassword());
    }//

}//class
