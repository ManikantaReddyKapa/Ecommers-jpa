package com.EcommersBackend.EcommersProject.UserService.Imp;

import com.EcommersBackend.EcommersProject.Entity.ProductEntity;
import com.EcommersBackend.EcommersProject.Models.ProductModel;
import com.EcommersBackend.EcommersProject.UserRepo.ProductRepo;
import com.EcommersBackend.EcommersProject.UserService.ProductService;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImp implements ProductService {

    ProductRepo productRepo;

    public ProductServiceImp(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    @Override
    public void addProduct(ProductModel productModel) {

        ProductEntity productEntity=new ProductEntity();
        productEntity.setName(productModel.getName());
        productEntity.setCategory(productModel.getCategory());
        productEntity.setPrice(productModel.getPrice());
        productEntity.setStock(productModel.getStock());
        productEntity.setDescription(productModel.getDescription());
        productEntity.setCreatedAt(productModel.getCreatedAt());
        productRepo.save(productEntity);


    }
}
