package com.usercart.usercartApp.service.impl;

import com.usercart.usercartApp.dto.ProductDTO;
import com.usercart.usercartApp.entity.ProductEntity;
import com.usercart.usercartApp.mappers.ProductMapper;
import com.usercart.usercartApp.repository.ProductRepository;
import com.usercart.usercartApp.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private ProductRepository productRepo;

    public ProductServiceImpl(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    @Override
    public List<ProductDTO> getProducts(String category, String search) {
        List<ProductEntity> entityList;
        List<ProductDTO> dtoList = new ArrayList<>();

        category = (category != null) ? category.trim() : null;
        search = (search != null) ? search.trim() : null;

        boolean hasCategory = category != null && !category.isEmpty();
        boolean hasSearch = search != null && !search.isEmpty();

        if(hasCategory && hasSearch){
            entityList = productRepo.findByCategoryAndNameContainingIgnoreCase(category, search);
        }else if(hasCategory){
            entityList = productRepo.findByCategory(category);
        }else if(hasSearch){
            entityList = productRepo.findByNameContainingIgnoreCase(search);
        }else{
            entityList = productRepo.findAll();
        }

        for(ProductEntity entity : entityList){
            dtoList.add(ProductMapper.productEntityToDto(entity));
        }

        return dtoList;
    }//

    @Override
    public ProductDTO addProduct(ProductDTO dto) {
       ProductEntity entity = ProductMapper.productDtoToEntity(dto);
       ProductEntity addProduct = productRepo.save(entity);
       return ProductMapper.productEntityToDto(addProduct);
    }//

}//class
