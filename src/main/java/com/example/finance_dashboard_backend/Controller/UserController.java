package com.example.finance_dashboard_backend.Controller;

import com.example.finance_dashboard_backend.Model.User;
import com.example.finance_dashboard_backend.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public User createUser(@RequestBody User user){
        return service.createUser(user);
    }

    @GetMapping
    public List<User> getAllUsers(){
        return service.getAllUser();
    }

}
