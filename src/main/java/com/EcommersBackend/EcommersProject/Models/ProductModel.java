package com.EcommersBackend.EcommersProject.Models;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter

public class ProductModel {

    private long id;
    private  String name;
    private String description;
    private  long price;
    private  long stock;
    private  String category;
    private  String createdAt;
}
