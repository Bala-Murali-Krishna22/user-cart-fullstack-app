package com.usercart.usercartApp.service.impl;

import com.usercart.usercartApp.dto.UserDTO;
import com.usercart.usercartApp.entity.UserEntity;
import com.usercart.usercartApp.mappers.UserMapper;
import com.usercart.usercartApp.repository.UserRepository;
import com.usercart.usercartApp.service.AuthService;
import com.usercart.usercartApp.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private UserRepository userRepo;
    private UserService userService;

    public AuthServiceImpl(UserRepository userRepo, UserService userService) {
        this.userRepo = userRepo;
        this.userService = userService;
    }

    @Override
    public String register(UserDTO dto) {
        String email = dto.getEmail().trim();
        UserEntity user = userRepo.findByEmail(email);

        if(user != null){
            return "User already exists";
        }

        userService.validate(dto);
        UserEntity entity = UserMapper.userDtoToEntity(dto);
        userRepo.save(entity);

        return "User registered successfully";
    }//

    @Override
    public String login(String email, String password) {
        UserEntity user = userRepo.findByEmail(email);

        if(user != null && user.getPassword().equals(password)){
            return "Login Successful";
        }

        return "Invalid Credentials";
    }//

}//class
