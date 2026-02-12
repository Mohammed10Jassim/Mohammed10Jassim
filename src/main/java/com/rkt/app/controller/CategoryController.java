package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.category.CategoryDto;
import com.rkt.app.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/add-category")
    public ResponseEntity<?> addNewCategory(@RequestBody()CategoryDto categoryDto){
        categoryService.addNewCategory(categoryDto);
        return ResponseEntity.ok("Category Added");
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllCategory(){
        return ResponseEntity.ok(categoryService.getAllCategory());
    }

    @GetMapping("/get-by-role")
    public ResponseEntity<?> getFilteredCategoriesForUser(){
        return ResponseEntity.ok(categoryService.getFilteredCategoriesForUser());
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateCategory(@RequestBody()CategoryDto categoryDto){
        categoryService.updateCategory(categoryDto);
        return ResponseEntity.ok("Category Updated");
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteCategory(@RequestParam("categoryId") long categoryId){
        categoryService.deleteCategory(categoryId);
        return ResponseEntity.ok("Category deleted");
    }

}
