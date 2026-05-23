package com.example.crud.controller;

import com.example.crud.dao.UserDao;
import com.example.crud.model.User;

public class UserController {

    public void save(User u){
        UserDao uDAO = new UserDao();
        uDAO.save(u);
    }
}
