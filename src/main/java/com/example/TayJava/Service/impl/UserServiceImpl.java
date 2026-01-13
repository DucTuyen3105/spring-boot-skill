package com.example.TayJava.Service.impl;

import com.example.TayJava.DTO.request.UserRequestDTO;
import com.example.TayJava.Exception.ResourceNotFoundException;
import com.example.TayJava.Service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public int addUser(UserRequestDTO userRequestDTO) {
        System.out.println("Save user to DB");
        System.out.println(userRequestDTO.getFirstName());
        System.out.println(userRequestDTO.getFirstName().equals("Tay"));
        if(userRequestDTO.getFirstName().equals("Tay"))
        {
            throw new ResourceNotFoundException("Tay khong ton tai");
        }
        return 0;
    }
}
