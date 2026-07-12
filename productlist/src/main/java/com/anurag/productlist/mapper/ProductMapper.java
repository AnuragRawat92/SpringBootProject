package com.anurag.productlist.mapper;

import com.anurag.productlist.dto.ProductDTO;
import com.anurag.productlist.entity.Category;
import com.anurag.productlist.entity.Product;

public class ProductMapper {
    public  static ProductDTO toProductDto(Product product){
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()
        );
    }
    public  static  Product toProductEntity(ProductDTO productDTO, Category category){
        Product product=new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);
        return product;
    }
}
