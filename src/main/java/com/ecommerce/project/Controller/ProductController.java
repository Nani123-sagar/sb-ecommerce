package com.ecommerce.project.Controller;

import com.ecommerce.project.Config.AppConstants;
import com.ecommerce.project.Payload.CategotyDTO;
import com.ecommerce.project.Payload.ProductDTO;
import com.ecommerce.project.Payload.ProductResponse;
import com.ecommerce.project.Sercive.ProductService;
import com.ecommerce.project.model.Category;
import com.ecommerce.project.model.Product;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService productService;
    @PostMapping("/admin/categories/{categoryId}/product")
    public ResponseEntity<ProductDTO> addProduct(@Valid @RequestBody  ProductDTO productDTO,
                                                 @PathVariable Long categoryId) {
        ProductDTO productDTOS = productService.addProduct(productDTO, categoryId);
        return new ResponseEntity<>(productDTOS, HttpStatus.CREATED);
    }
        @GetMapping("public/products")
        public ResponseEntity<ProductResponse> getAllProducts(
                @RequestParam(name="PageNumber",defaultValue=AppConstants.PAGE_NUMBER) Integer pageNumber,
    @RequestParam(name="PageSize",defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
    @RequestParam(name="SortBy",defaultValue = AppConstants.sortByProduct) String sortBy,
    @RequestParam(name="SortOrder",defaultValue = AppConstants.order) String sortOrder
        )
        {
             ProductResponse productResponse=productService.getAllProducts(pageNumber,pageSize,sortBy,sortOrder);
             return new ResponseEntity<>(productResponse,HttpStatus.OK);
        }
    @GetMapping("public/categories/{categoryid}/products")
    public ResponseEntity<ProductResponse> getAllProductsByCategory(@PathVariable Long categoryid,@RequestParam(name="PageNumber",defaultValue=AppConstants.PAGE_NUMBER) Integer pageNumber,
                                                                    @RequestParam(name="PageSize",defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
                                                                    @RequestParam(name="SortBy",defaultValue = AppConstants.sortByProduct) String sortBy,
                                                                    @RequestParam(name="SortOrder",defaultValue = AppConstants.order) String sortOrder)
    {
        ProductResponse productResponse=productService.getAllProductsByCategory(categoryid,pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }
    @GetMapping("public/products/keyword/{keyword}")
    public ResponseEntity<ProductResponse> getAllByKeyword(@PathVariable String keyword,@RequestParam(name="PageNumber",defaultValue=AppConstants.PAGE_NUMBER) Integer pageNumber,
                                                           @RequestParam(name="PageSize",defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
                                                           @RequestParam(name="SortBy",defaultValue = AppConstants.sortByProduct) String sortBy,
                                                           @RequestParam(name="SortOrder",defaultValue = AppConstants.order) String sortOrder)
    {
        ProductResponse productResponse=productService.getAllProductsByKeyword(keyword,pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(productResponse,HttpStatus.FOUND);
    }
    @PutMapping("admin/products/{productid}")
    public ResponseEntity<ProductDTO> updateProduct(@Valid @RequestBody ProductDTO productDTO, @PathVariable Long productid)
    {
        ProductDTO productDTOS=productService.updateProduct(productDTO,productid);
        return new ResponseEntity<>(productDTOS,HttpStatus.OK);
    }
    @DeleteMapping("admin/products/{productid}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long productid)
    {
        ProductDTO productDTO=productService.deleteProduct(productid);
        return new ResponseEntity<>(productDTO,HttpStatus.OK);
    }
    @PutMapping("products/{productid}/image")
    public ResponseEntity<ProductDTO> updateProductByIMage(@PathVariable Long productid,
            @RequestParam("image")MultipartFile image) throws IOException
    {
        ProductDTO updatedProduct=productService.updateProductByImage(productid,image);
        return new ResponseEntity<>(updatedProduct,HttpStatus.OK);


    }







}
