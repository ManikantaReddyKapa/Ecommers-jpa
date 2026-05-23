package com.EcommersBackend.EcommersProject.UserRepo;

import com.EcommersBackend.EcommersProject.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserEntity, Long> {
}
