package com.anurag.productlist.controller;

import com.anurag.productlist.dto.ProductDTO;
import com.anurag.productlist.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products/")
@AllArgsConstructor
public class ProductController {
    private ProductService productService;
    @PostMapping
    public ProductDTO createProduct(@RequestBody ProductDTO productDTO){
             return productService.createProduct(productDTO);

    }
    @GetMapping
    public List<ProductDTO> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public  ProductDTO updateProduct(@PathVariable Long id , @RequestBody ProductDTO productDTO){
       return productService.updateProduct(id,productDTO);
    }
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long  id){
        return productService.deleteProduct(id);
    }

}
