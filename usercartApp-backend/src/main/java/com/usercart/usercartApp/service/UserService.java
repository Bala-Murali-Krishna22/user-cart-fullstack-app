package com.usercart.usercartApp.service;

import com.usercart.usercartApp.dto.UserDTO;

import java.util.List;

public interface UserService {

    //validations
    void validate(UserDTO dto);

    //add
    UserDTO addUser(UserDTO dto);

    //update
    UserDTO updateUser(Long id, UserDTO dto);

    //delete
    void deleteUser(Long id);

    //get all
    List<UserDTO> getAllUsers();

}//interface
