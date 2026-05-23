package com.EcommersBackend.EcommersProject.UserService;

import com.EcommersBackend.EcommersProject.Models.UserModel;

public interface UserService {
    void registerUser(UserModel userModel);

    UserModel viewProfile(long id);

    void updateUser(UserModel userModel, long id);

    void deleteUser(long id);
}
