package Crude.app.CRUD.controller;


import Crude.app.CRUD.model.User;
import Crude.app.CRUD.resource.UserRequest;
import Crude.app.CRUD.respository.UserRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    private final UserRepo userRepo;
    public UserController(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @GetMapping("/User")
    public ResponseEntity<List<User>> getAllUsers(){

       return ResponseEntity.ok(this.userRepo.findAll());
    }

    @PostMapping("/User")
    public ResponseEntity<User> createUser(@RequestBody UserRequest userRequest){

        User user = new User();
        user.setName(userRequest.getName());
        user.setOccupation(user.getOccupation());

        return ResponseEntity.status(201).body(this.userRepo.save(user));
        
    }

}
