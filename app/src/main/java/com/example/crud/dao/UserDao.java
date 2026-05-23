package com.example.crud.dao;

import com.example.crud.model.User;
import com.example.crud.service.UserService;

public class UserDao {

    public void save(User u){
        UserService uService = new UserService();
        uService.save(u);
    }
}
