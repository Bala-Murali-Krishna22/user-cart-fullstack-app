package com.usercart.usercartApp.service;

import com.usercart.usercartApp.dto.ProductDTO;

import java.util.List;

public interface ProductService {

    //Get all
    List<ProductDTO> getProducts(String category, String search);

    //add
    ProductDTO addProduct(ProductDTO dto);

}//interface
