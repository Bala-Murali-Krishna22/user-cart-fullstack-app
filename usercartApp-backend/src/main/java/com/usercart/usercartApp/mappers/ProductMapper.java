package com.usercart.usercartApp.mappers;

import com.usercart.usercartApp.dto.ProductDTO;
import com.usercart.usercartApp.entity.ProductEntity;

public class ProductMapper {

    public static ProductDTO productEntityToDto(ProductEntity entity){
       ProductDTO dto = new ProductDTO();

       dto.setId(entity.getId());
       dto.setName(entity.getName());
       dto.setCategory(entity.getCategory());
       dto.setPrice(entity.getPrice());

       return dto;
    }//

    public static ProductEntity productDtoToEntity(ProductDTO dto){
        ProductEntity entity = new ProductEntity();

        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setCategory(dto.getCategory());
        entity.setPrice(dto.getPrice());

        return entity;
    }//

}//class
