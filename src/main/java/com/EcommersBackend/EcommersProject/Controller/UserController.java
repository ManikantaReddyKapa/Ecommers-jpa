package com.EcommersBackend.EcommersProject.Controller;

import com.EcommersBackend.EcommersProject.Models.UserModel;
import com.EcommersBackend.EcommersProject.UserService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController

public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/user")
    String registerUser(@RequestBody UserModel userModel){

        userService.registerUser(userModel);




        return "USER CREATED";
    }

    @GetMapping("/user/{id}")
    UserModel viewProfile(@PathVariable long id){
        return userService.viewProfile(id);
    }

    @PutMapping("/user/{id}")
    ResponseEntity<String> updateUser(@RequestBody UserModel userModel, @PathVariable long id){



        try{
            userService.updateUser(userModel,id);

            return new ResponseEntity<>("user updated", HttpStatus.OK);
        } catch (ResponseStatusException e) {

            return  new ResponseEntity<>(e.getMessage(),e.getStatusCode());

        }
    }

    @DeleteMapping("/user/{id}")
    ResponseEntity<String> deleteUser(@PathVariable long id){
     try{
         userService.deleteUser(id);

         return new ResponseEntity<>("user is deleted", HttpStatus.OK);

     } catch (ResponseStatusException e) {
         return   new ResponseEntity<>(e.getMessage(),e.getStatusCode());     }
    }






}
