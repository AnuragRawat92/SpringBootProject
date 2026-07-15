package com.anurag.productlist.controller;

import com.anurag.productlist.dto.ProductDTO;
import com.anurag.productlist.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products/")
@AllArgsConstructor
@Tag(
        name = "Product Crud api",
        description = "create update delete "
)
public class ProductController {
    private ProductService productService;
    @Operation(
            summary = "post product",
            description = "rest api to post product"
    )
    @PreAuthorize("hasAuthority('OLE_SELLER')")
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody ProductDTO productDTO){
        ProductDTO savedProduct=productService.createProduct(productDTO);
             return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);

    }
    @Operation(
            summary = "Fetch all product",
            description = "rest api to fetch all products"
    )
    @GetMapping
    public List<ProductDTO> getAllProducts(){
        return productService.getAllProducts();
    }

    @Operation(
            summary = "Fetch product by id",
            description = "rest api to fetch product by id"
    )
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }
    @Operation(
            summary = "update product",
            description = "rest api to update product"
    )
    @PutMapping("/{id}")
    public  ProductDTO updateProduct(@PathVariable Long id , @RequestBody ProductDTO productDTO){
       return productService.updateProduct(id,productDTO);
    }
    @Operation(
            summary = "delete  product",
            description = "rest api to dleete product"
    )
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long  id){
        return productService.deleteProduct(id);
    }

}
