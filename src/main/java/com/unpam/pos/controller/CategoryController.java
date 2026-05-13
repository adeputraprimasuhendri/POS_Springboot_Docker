package com.unpam.pos.controller;

import com.unpam.pos.model.Category;
import com.unpam.pos.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // http://localhost/api/categories
    @GetMapping()
    public List<Category> findAll(){
        return categoryService.findAll();
    }

}
