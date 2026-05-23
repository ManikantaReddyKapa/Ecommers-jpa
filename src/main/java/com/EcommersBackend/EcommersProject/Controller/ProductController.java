package com.EcommersBackend.EcommersProject.Controller;

import com.EcommersBackend.EcommersProject.Models.ProductModel;
import com.EcommersBackend.EcommersProject.UserService.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    ProductService productService;

    @PostMapping("/addProduct")
    ResponseEntity<String> addProduct(@RequestBody  ProductModel productModel){


        productService.addProduct( productModel);

        return new ResponseEntity<>("product added succussfully", HttpStatus.OK);


    }
}
