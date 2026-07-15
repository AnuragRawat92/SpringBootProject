package com.anurag.productlist.service;

import com.anurag.productlist.dto.ProductDTO;
import com.anurag.productlist.entity.Category;
import com.anurag.productlist.entity.Product;
import com.anurag.productlist.exception.CategoryNotFoundException;
import com.anurag.productlist.mapper.ProductMapper;
import com.anurag.productlist.repository.CategoryRepository;
import com.anurag.productlist.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;
    public ProductDTO createProduct(ProductDTO productDTO){

        Category category=categoryRepository.findById(productDTO.getCategoryId()).orElseThrow(()->new CategoryNotFoundException("Category not found"));
     Product product= ProductMapper.toProductEntity(productDTO,category);
     product=productRepository.save(product);
      return ProductMapper.toProductDTO(product);
    }
    public List<ProductDTO> getAllProducts(){
        return  productRepository.findAll().stream().map(ProductMapper::toProductDTO).toList();
    }
    public ProductDTO getProductById(Long id){
        Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("Product exception"));
        return ProductMapper.toProductDTO(product);
    }
    public ProductDTO updateProduct(Long id,ProductDTO productDTO){
        Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("Product exception"));
       Category category= categoryRepository.findById(productDTO.getCategoryId()).orElseThrow(()->new RuntimeException("catergory exception"));
       product.setName(productDTO.getName());
       product.setDescription(productDTO.getDescription());
       product.setPrice(productDTO.getPrice());
       product.setCategory(category);
       productRepository.save(product);
       return ProductMapper.toProductDTO(product);
    }
    public String deleteProduct(Long id){
        productRepository.deleteById(id);
        return "Product"+ id +"has been deleted";
    }
}
