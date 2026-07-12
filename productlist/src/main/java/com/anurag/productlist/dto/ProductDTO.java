package com.anurag.productlist.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private  long id;
    private String name;
    private String description;
    private Double price;
    private  Long CategoryId;
    
}
