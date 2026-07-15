package com.anurag.productlist.controller;

import com.anurag.productlist.dto.CategoryDTO;
import com.anurag.productlist.exception.CategoryAlreadyExistException;
import com.anurag.productlist.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
@Tag(
        name = "Category Crud api",
        description = "create update delete "
)
public class CategoryController {
    private CategoryService categoryService;

    @Operation(
            summary = "Fetch all categories",
            description = "rest api to fetch all categories"
    )
    @GetMapping
    public List<CategoryDTO> getAllCategories(){
        return categoryService.getAllCategories();
    }
    @Operation(
            summary = "Fetch  categories by id",
            description = "rest api to fetch  categories by id"
    )
    @GetMapping("/{id}")
    public CategoryDTO getCategoryById(@PathVariable Long id){
          return categoryService.getCategoryById(id);
    }
    @Operation(
            summary = "post categories",
            description = "rest api to post categories"
    )
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CategoryDTO categoryDTO){
//        try{
         CategoryDTO savedCategory =  categoryService.createCategory(categoryDTO);
         return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
//        }
//        catch ( CategoryAlreadyExistException ex){
//            return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
//        }

//        return new ResponseEntity<>(categoryService.createCategory(categoryDTO),HttpStatus.CREATED);
    }
    @Operation(
            summary = "delete categories",
            description = "rest api to delete categories"
    )
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id){
      return  categoryService.deleteCategory(id);
    }
 }
