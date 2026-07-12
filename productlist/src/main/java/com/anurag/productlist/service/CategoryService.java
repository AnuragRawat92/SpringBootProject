package com.anurag.productlist.service;

import com.anurag.productlist.dto.CategoryDTO;
import com.anurag.productlist.entity.Category;
import com.anurag.productlist.mapper.CategoryMapper;
import com.anurag.productlist.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryService {
    private CategoryRepository categoryRepository;

    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category= CategoryMapper.toCategoryEntity(categoryDTO);
        category=categoryRepository.save(category);
      return  CategoryMapper.toCategoryDTO(category);

    }
}
