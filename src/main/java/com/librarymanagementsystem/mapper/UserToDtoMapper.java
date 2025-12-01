package com.librarymanagementsystem.mapper;

import com.librarymanagementsystem.dto.RequestUserDto;
import com.librarymanagementsystem.dto.ResponseDto;
import com.librarymanagementsystem.entity.Users;
import org.apache.catalina.User;

public class UserToDtoMapper {

    public static  Users dtoToUser(RequestUserDto requestUserDto){
        Users users=new Users();
        users.setUserName(requestUserDto.getUserName().toUpperCase());
        users.setEmail(requestUserDto.getEmail().toUpperCase());
        users.setPassword(requestUserDto.getPassword());
        users.setPhoneNumber(requestUserDto.getPhoneNumber());
        return users;

    }
    public static ResponseDto userToDto(Users users){
        ResponseDto responseDto=new ResponseDto();
        responseDto.setUserId(users.getUserId());
        responseDto.setUserName(users.getUserName());

        return responseDto;
    }

}
