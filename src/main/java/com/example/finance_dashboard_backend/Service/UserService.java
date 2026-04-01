package com.example.finance_dashboard_backend.Service;

import com.example.finance_dashboard_backend.Model.User;
import com.example.finance_dashboard_backend.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
        @Autowired
        private UserRepo repo;

            public User createUser(User user){
                return repo.save(user);
            }
            public List<User> getAllUser(){
                return repo.findAll();
            }
    }

