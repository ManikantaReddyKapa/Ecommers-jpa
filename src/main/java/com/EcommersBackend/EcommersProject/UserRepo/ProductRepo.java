package com.EcommersBackend.EcommersProject.UserRepo;

import com.EcommersBackend.EcommersProject.Entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<ProductEntity,Long> {
}
