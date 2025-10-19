package org.sid.rest_tp.controller;

import org.sid.rest_tp.model.User;
import org.sid.rest_tp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private UserService userService;
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/user/{p}")
    public User getUser(@PathVariable("p") Integer id){
        User user = userService.getUser(id);
        if(user != null){
            return user;
        }
        return null;
    }
    @GetMapping("/users")
    public List<User> getUsers(){
        return userService.getUserList();
    }

    @PostMapping("/add")
    public String addUser(@RequestBody User user){
        return userService.addUser(user);
    }
    @DeleteMapping("/supp")
    public void SupprimerUser(@RequestParam("p") Integer id){
        userService.suppUser(id);
    }

    @PutMapping("/update/{p}")
    public String UpdateUser(@PathVariable("p") int id, @RequestBody User user){
        return userService.updateUser(id,user);
    }
}
