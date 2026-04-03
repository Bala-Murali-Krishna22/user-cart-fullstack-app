package com.usercart.usercartApp.service.impl;

import com.usercart.usercartApp.dto.UserDTO;
import com.usercart.usercartApp.entity.UserEntity;
import com.usercart.usercartApp.mappers.UserMapper;
import com.usercart.usercartApp.repository.UserRepository;
import com.usercart.usercartApp.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepo;

    public UserServiceImpl(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public void validate(UserDTO dto) {
        if(dto.getName() == null || dto.getName().trim() == ""){
            throw new RuntimeException("Name field is required");
        }

        if(dto.getEmail() == null || dto.getEmail().trim() == ""){
            throw new RuntimeException("Email field is required");
        }

        if(dto.getPassword() == null || dto.getPassword().length()<6
                || dto.getPassword().length()>8){
            throw  new RuntimeException("Password must be 6-8 chars");
        }

    }//

    @Override
    public UserDTO addUser(UserDTO dto) {
        validate(dto);
        UserEntity entity = UserMapper.userDtoToEntity(dto);
        UserEntity saved = userRepo.save(entity);
        return UserMapper.userEntityToDto(saved);
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        validate(dto);

        UserEntity existingUser = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setName(dto.getName());
        existingUser.setEmail(dto.getEmail());
        existingUser.setPassword(dto.getPassword());

        UserEntity updateUser = userRepo.save(existingUser);

        return UserMapper.userEntityToDto(updateUser);
    }

    @Override
    public void deleteUser(Long id) {
        UserEntity existingUser = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepo.deleteById(id);
    }//

    @Override
    public List<UserDTO> getAllUsers() {
        List<UserEntity> entityList = userRepo.findAll();
        List<UserDTO> dtoList = new ArrayList<>();

        for(UserEntity entity : entityList){
            dtoList.add(UserMapper.userEntityToDto(entity));
        }

        return dtoList;
    }//

}//class
