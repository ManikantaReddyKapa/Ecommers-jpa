package com.EcommersBackend.EcommersProject.Models;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Getter
@Setter
public class UserModel {

    private long id;
    private  String name;
    private  String email;
    private  String password;
    private  String role;
    private LocalDate createAt;




}
