package com.ecommerce.project.Sercive;

import com.ecommerce.project.Payload.CategoryResponse;
import com.ecommerce.project.Payload.CategotyDTO;
import com.ecommerce.project.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;
public interface  CategoryService {
    CategoryResponse getAllCategories(Integer pageno,Integer pagesize,String sortBy,String order);
    CategotyDTO createCategory(CategotyDTO categoryDTO);

    CategotyDTO deleteCategory(long id);
    CategotyDTO updateCategory(CategotyDTO categotyDTO, long id);
}
