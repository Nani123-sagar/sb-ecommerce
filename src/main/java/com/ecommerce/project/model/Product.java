package com.ecommerce.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    @Size(min=3,message = "product name must be atleast 3 characters")
    private String productName;
    @NotBlank
    @Size(min=8,message = "product name must be atleast 8   characters")
    private String description;
    private String image;
    private double discount;
    private Integer quantity;
    private double price;
    private double specialprice;

    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;


}
