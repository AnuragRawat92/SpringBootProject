package com.anurag.productlist.service;

import com.anurag.productlist.dto.CategoryDTO;
import com.anurag.productlist.entity.Category;
import com.anurag.productlist.exception.CategoryAlreadyExistException;
import com.anurag.productlist.mapper.CategoryMapper;
import com.anurag.productlist.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CategoryService {
    private CategoryRepository categoryRepository;

    public List<CategoryDTO> getAllCategories(){

       return categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDTO).toList();
    }
    public CategoryDTO getCategoryById(Long id){
        Category category=categoryRepository.findById(id).orElseThrow(()->new RuntimeException("category exception!"));
        return CategoryMapper.toCategoryDTO(category);
    }
    public String deleteCategory(Long id){
        categoryRepository.deleteById(id);
        return "Category"+ id +"has been deleted";
    }
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
     Optional<Category> optionalCategory= categoryRepository.findByName(categoryDTO.getName());
     if(optionalCategory.isPresent()){
         throw new CategoryAlreadyExistException("category already exist" + categoryDTO.getName());
     }
        Category category= CategoryMapper.toCategoryEntity(categoryDTO);
        category=categoryRepository.save(category);
      return  CategoryMapper.toCategoryDTO(category);

    }
}
