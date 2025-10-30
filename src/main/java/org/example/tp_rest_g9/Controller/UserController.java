package org.example.tp_rest_g9.Controller;
import org.example.tp_rest_g9.model.User;
import org.example.tp_rest_g9.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
public class UserController
{
    private UserService userService;
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/user/{p}")
    public User getUser(@PathVariable("p") Integer id){
        User user=userService.getUser(id);
        if(user!=null){
            return user;
        }
        return null;
    }
    @GetMapping("/users")
    public List<User> getUsers(){
        return userService.getUsers();
    }
    @PostMapping("/add")
    public User addUtilisateur(@RequestBody User user){
        return userService.addUser(user);
    }


    @PutMapping("/update/{p}")
    public User updateUser(@PathVariable("p") int id, @RequestBody User user){
        return userService.updateUser(id, user);
    }


    @DeleteMapping("/supp")
    public String SupprimerUser(@RequestParam("p") Integer id) {
        return userService.deleteUser(id);
    }


}