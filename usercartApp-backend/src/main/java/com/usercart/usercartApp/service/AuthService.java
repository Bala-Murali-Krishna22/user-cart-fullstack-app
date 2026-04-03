package com.usercart.usercartApp.service;

import com.usercart.usercartApp.dto.UserDTO;

public interface AuthService {

    //register
    String register(UserDTO dto);

    //login
    String login(String email, String password);

}//
