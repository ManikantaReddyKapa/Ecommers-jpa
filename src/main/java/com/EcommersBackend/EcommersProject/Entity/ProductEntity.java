package com.EcommersBackend.EcommersProject.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Setter
@Getter
@Table(name  ="product")
public class ProductEntity {
   @Id
   @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
   @Column(nullable = false)
    private  String name;
    private String description;

    private  long price;
    private  long stock;
    private  String category;
    private  String createdAt;

}
