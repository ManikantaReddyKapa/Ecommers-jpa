package com.EcommersBackend.EcommersProject.UserService.Imp;

import com.EcommersBackend.EcommersProject.Entity.UserEntity;
import com.EcommersBackend.EcommersProject.Models.UserModel;
import com.EcommersBackend.EcommersProject.UserRepo.UserRepo;
import com.EcommersBackend.EcommersProject.UserService.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    UserRepo userRepo;


    @Override
    public void registerUser(UserModel userModel) {
        UserEntity userEntity=new UserEntity();
        userEntity.setName(userModel.getName());
        userEntity.setEmail(userModel.getEmail());
        userEntity.setRole(userModel.getRole());
        userEntity.setPassword(userModel.getPassword());
        userEntity.setCreateAt(userModel.getCreateAt());




        userRepo.save(userEntity);
    }

    @Override
    public UserModel viewProfile(long id) {
        UserModel userModel=new UserModel();

        Optional<UserEntity> userEntity=userRepo.findById(id);
        
        if(userEntity.isPresent()){
            userModel.setId(userEntity.get().getId());
            userModel.setName(userEntity.get().getName());
            userModel.setEmail(userEntity.get().getEmail());
            userModel.setRole(userEntity.get().getRole());
            userModel.setPassword(userEntity.get().getPassword());
            userModel.setCreateAt(userEntity.get().getCreateAt());
            return  userModel;
            
        }
        else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"user not exsit with the id");
        }
       



        
    }

    @Override
    public void updateUser(UserModel userModel, long id) {

        Optional<UserEntity> userEntity1=userRepo.findById(id);

        if(userEntity1.isPresent()){
            UserEntity userEntity=userEntity1.get();
            userEntity.setName(userModel.getName());
            userEntity.setEmail(userModel.getEmail());
            userEntity.setPassword(userModel.getPassword());
            userEntity.setRole(userModel.getRole());
            userEntity.setCreateAt(userModel.getCreateAt());
            userRepo.save(userEntity);

        }
        else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"user not exist");
        }

    }

    @Override
    public void deleteUser(long id) {
        Optional<UserEntity> userEntity1=userRepo.findById(id);
        if(userEntity1.isPresent()){
            userRepo.deleteById(id);

        }else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"user not exist");
        }




    }
}
