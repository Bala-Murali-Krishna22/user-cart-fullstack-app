package com.usercart.usercartApp.mappers;

import com.usercart.usercartApp.dto.UserDTO;
import com.usercart.usercartApp.entity.UserEntity;

public class UserMapper {

    public static UserEntity userDtoToEntity(UserDTO dto){
        UserEntity entity = new UserEntity();

        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());

        return entity;
    }//

    public static UserDTO userEntityToDto(UserEntity entity){
       UserDTO dto = new UserDTO();

       dto.setId(entity.getId());
       dto.setName(entity.getName());
       dto.setEmail(entity.getEmail());
       dto.setPassword(entity.getPassword());

       return dto;
    }//



}//class
