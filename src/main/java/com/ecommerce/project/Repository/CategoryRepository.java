package com.ecommerce.project.Repository;

import com.ecommerce.project.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    Category findByCategoryname(@NotBlank @Size(min=5,message = "category name must be atleast length 5") String categoryname);
}
