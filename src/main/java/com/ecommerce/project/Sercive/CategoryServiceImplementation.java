package com.ecommerce.project.Sercive;

import com.ecommerce.project.Exception.APIException;
import com.ecommerce.project.Exception.ResourceNotFoundException;
import com.ecommerce.project.Payload.CategoryResponse;
import com.ecommerce.project.Payload.CategotyDTO;
import com.ecommerce.project.Repository.CategoryRepository;
import com.ecommerce.project.model.Category;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImplementation implements CategoryService {

    @Autowired
   private CategoryRepository categoryRepository;
    @Autowired
    private ModelMapper modelMapper;
    public CategoryResponse getAllCategories(Integer pageno,Integer pagesize,String sortBy,String order)
    {
        Sort sortByandOrder=order.equalsIgnoreCase("asc")?
                Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();
        Pageable pagedetals= PageRequest.of(pageno,pagesize,sortByandOrder);
        Page<Category> categoryPage=categoryRepository.findAll(pagedetals);
       List<Category> categories=categoryPage.getContent();
        if(categories.isEmpty())
        {
           throw new APIException("NO CATEGORIES EXIST");
        }
        List<CategotyDTO> categorydto=categories.stream()
                .map(category -> modelMapper.map(category, CategotyDTO.class))
                .toList();
        CategoryResponse categoryResponse=new CategoryResponse();
        categoryResponse.setContent(categorydto);
        categoryResponse.setPageno(categoryPage.getNumber());
        categoryResponse.setPagesize(categoryPage.getSize());
        categoryResponse.setTotal(categoryPage.getTotalElements());
        categoryResponse.setTotalpages(categoryPage.getTotalPages());
        categoryResponse.setLastpage(categoryPage.isLast());
        return categoryResponse;
    }
    public CategotyDTO createCategory(CategotyDTO categotyDTO)
    {
        Category category=modelMapper.map(categotyDTO,Category.class);
        Category saved=categoryRepository.findByCategoryname(category.getCategoryname());

        if(saved != null)
        {
            throw new APIException("category with "+category.getCategoryname()+" already exists");
        }

        Category savedcategory=categoryRepository.save(category);
        CategotyDTO categotyDTOs=modelMapper.map(savedcategory,CategotyDTO.class);
        return categotyDTOs;

    }

    @Override
    public CategotyDTO deleteCategory(long id) {
        Category savedcategories=categoryRepository.
                findById(id).orElseThrow (() ->new ResourceNotFoundException("Category","categoryname",String.valueOf(id)));
            categoryRepository.delete(savedcategories);
            CategotyDTO categotyDTO=modelMapper.map(savedcategories,CategotyDTO.class);
            return categotyDTO;

    }

    @Override
    public CategotyDTO updateCategory(CategotyDTO categotyDTO, long id) {
        Category category=modelMapper.map(categotyDTO,Category.class);
        Category savedcategories=categoryRepository.
                findById(id).orElseThrow (() -> new ResourceNotFoundException("Category","categoryname",String.valueOf(id)));
        category.setCategoryid(id);
        Category saved=categoryRepository.save(category);
        CategotyDTO categotyDTOs=modelMapper.map(saved,CategotyDTO.class);
        return categotyDTOs;





    }


}
