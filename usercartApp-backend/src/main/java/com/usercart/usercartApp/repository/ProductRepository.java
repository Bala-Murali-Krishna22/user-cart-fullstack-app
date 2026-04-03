package com.usercart.usercartApp.repository;

import com.usercart.usercartApp.dto.ProductDTO;
import com.usercart.usercartApp.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findByCategory(String category);

    List<ProductEntity> findByNameContainingIgnoreCase(String name);

    List<ProductEntity> findByCategoryAndNameContainingIgnoreCase(String category, String name);

}//class
