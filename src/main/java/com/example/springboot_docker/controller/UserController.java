package com.example.springboot_docker.controller;

import com.example.springboot_docker.entity.Users;
import com.example.springboot_docker.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserRepository repository;

    @GetMapping("/getUsers")
    public List<Users> getUsers() {
        return repository.findAll();
    }

    @GetMapping("/addUsers")
    public String addUsers() {
        Users users = new Users();
        users.setName("Leo");
        users.setAge("28");
        repository.save(users);
        return "New user added";
    }

}
