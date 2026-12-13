package com.ecommerce.project.Controller;

import com.ecommerce.project.Config.AppConstants;
import com.ecommerce.project.Payload.CategoryResponse;
import com.ecommerce.project.Payload.CategotyDTO;
import com.ecommerce.project.Sercive.CategoryService;
import com.ecommerce.project.model.Category;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @GetMapping("/api/public/categories")
    public ResponseEntity<CategoryResponse> getAllCategories(@RequestParam(name="pageno",defaultValue = AppConstants.PAGE_NUMBER) Integer pageno,
                                                             @RequestParam(name="pagesize",defaultValue = AppConstants.PAGE_SIZE) Integer pagesize,
                                                          @RequestParam(name="sortBy",defaultValue = AppConstants.sortByProduct) String sortBy,
    @RequestParam(name="order",defaultValue = AppConstants.order) String order)

    {
        CategoryResponse categories =categoryService.getAllCategories(pageno,pagesize,sortBy,order);
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }
    @GetMapping("/api/public/echo")
    public ResponseEntity<String> getMessage(@RequestParam(name="message") String message)

    {
        return new ResponseEntity<>("echoed message "+message,HttpStatus.OK);
    }

    @PostMapping("/api/public/categories")
    public ResponseEntity<CategotyDTO> createCategory(@Valid @RequestBody CategotyDTO categotyDTO)
    {

        CategotyDTO categotyDTO1=categoryService.createCategory(categotyDTO);
        return new ResponseEntity<>(categotyDTO1,HttpStatus.CREATED);
    }
    @DeleteMapping("/api/public/categories/{id}")
    public ResponseEntity<CategotyDTO> deleteCategory(@PathVariable long id)
    {

            CategotyDTO status = categoryService.deleteCategory(id);
            return new ResponseEntity<>(status, HttpStatus.OK);


    }
    @PutMapping("/api/public/categories/{id}")
    public ResponseEntity<CategotyDTO> updateCategory(@RequestBody CategotyDTO categotyDTO,@PathVariable long id)
    {

            CategotyDTO updatedCategory = categoryService.updateCategory(categotyDTO,id);
            return new ResponseEntity<>(updatedCategory, HttpStatus.OK);


    }



}
