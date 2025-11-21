package com.Propoj.Fullstack_backend.cotroller;

import com.Propoj.Fullstack_backend.model.User;
import com.Propoj.Fullstack_backend.reposistory.UserReposistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
public class UserControlloer {
    @Autowired
    private UserReposistory userReposistory; //createing interface ()object

    @PostMapping("/user")
    User newUser (@RequestBody User newUser){
        return userReposistory.save(newUser); // save data whatever post
    }
    @GetMapping("/users")
    List<User> getAllUsers(){
        return userReposistory.findAll();
    }
}
