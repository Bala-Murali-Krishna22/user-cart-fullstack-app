package com.usercart.usercartApp.controller;

import com.usercart.usercartApp.dto.UserDTO;
import com.usercart.usercartApp.dto.UserLoginDto;
import com.usercart.usercartApp.entity.UserEntity;
import com.usercart.usercartApp.mappers.UserMapper;
import com.usercart.usercartApp.repository.UserRepository;
import com.usercart.usercartApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<UserDTO> addUser(@RequestBody UserDTO dto){
        UserDTO savedUser = userService.addUser(dto);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }//

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable("id") Long id, @RequestBody UserDTO dto){
        UserDTO updateUser = userService.updateUser(id, dto);
        return new ResponseEntity<>(updateUser, HttpStatus.OK);//201
    }//

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build(); //204
    }//

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        List<UserDTO> getAll = userService.getAllUsers();

        if(getAll.isEmpty()){
            return ResponseEntity.noContent().build(); // 204
        }

        return new ResponseEntity<>(getAll, HttpStatus.OK);
    }//

}//
