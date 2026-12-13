    package com.ecommerce.project.Sercive;

    import com.ecommerce.project.Exception.APIException;
    import com.ecommerce.project.Exception.ResourceNotFoundException;
    import com.ecommerce.project.Payload.ProductDTO;
    import com.ecommerce.project.Payload.ProductResponse;
    import com.ecommerce.project.Repository.CategoryRepository;
    import com.ecommerce.project.Repository.ProductRepository;
    import com.ecommerce.project.model.Category;
    import com.ecommerce.project.model.Product;
    import org.modelmapper.ModelMapper;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.beans.factory.annotation.Value;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.PageRequest;
    import org.springframework.data.domain.Pageable;
    import org.springframework.data.domain.Sort;
    import org.springframework.stereotype.Service;
    import org.springframework.web.multipart.MultipartFile;

    import java.io.IOException;
    import java.util.List;

    import static com.ecommerce.project.Config.AppConstants.sortByProduct;

    @Service
    public class ProductServiceImplementation implements ProductService{
        @Autowired
        private CategoryRepository categoryRepository;
        @Autowired
        private ProductRepository productRepository;
        @Autowired
        private ModelMapper modelMapper;
        @Autowired
        private FileService fileService;
        @Value("${project.image}")
        private String path;
        public ProductDTO addProduct(ProductDTO productDTO, Long categoryid) {
            Product product = modelMapper.map(productDTO, Product.class);
            Category category = categoryRepository.findById(categoryid).orElseThrow(() ->
                    new ResourceNotFoundException("Category", "categoryid", String.valueOf(categoryid)));
            boolean ifProductNotPresent = true;
            List<Product> products = category.getProducts();
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getProductName().equals(product.getProductName())) {
                    ifProductNotPresent = false;
                    break;
                }

            }
            if (ifProductNotPresent) {
                product.setCategory(category);
                product.setImage("default.png");
                double specialPrice = product.getPrice() - (product.getDiscount() * 0.01 * product.getPrice());

                product.setSpecialprice(specialPrice);
                Product savedProduct = productRepository.save(product);
                return modelMapper.map(savedProduct, ProductDTO.class);

            } else {
                throw  new APIException("PRODUDCT ALREADY EXIST");

            }

        }

        public ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
           Sort soryByandOrder=sortOrder.equalsIgnoreCase("asc")?
                   Sort.by(sortByProduct).ascending():
                   Sort.by(sortByProduct).descending();
            Pageable pageDetails= PageRequest.of(pageNumber,pageSize,soryByandOrder);
            Page<Product> pageProducts=productRepository.findAll(pageDetails);
            List<Product> products=pageProducts.getContent();

            List<ProductDTO> productDTOS=products.stream()
                    .map(product->modelMapper.map(product,ProductDTO.class))
                    .toList();


            if(products.isEmpty()){
                throw new APIException("NO PRODUCT AVAILABLE");
            }
            ProductResponse response=new ProductResponse();

            response.setContent(productDTOS);
            response.setPageNumber(pageProducts.getNumber());
            response.setPageSize(pageProducts.getSize());
            response.setTotalPages(pageProducts.getTotalElements());
            response.setTotalPages((long) pageProducts.getTotalPages());
            response.setLastPage(pageProducts.isLast());
            return response;
        }

        public ProductResponse getAllProductsByCategory(Long categoryid, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
            Category category=categoryRepository.findById(categoryid).orElseThrow(()->
                    new ResourceNotFoundException("Category","categoryid",String.valueOf(categoryid)));

            Sort soryByandOrder=sortOrder.equalsIgnoreCase("asc")?
                    Sort.by(sortByProduct).ascending():
                    Sort.by(sortByProduct).descending();
            Pageable pageDetails= PageRequest.of(pageNumber,pageSize,soryByandOrder);
            Page<Product> pageProducts=productRepository.findByCategoryOrderByPriceAsc(category,pageDetails);
            List<Product> products=pageProducts.getContent();

            List<ProductDTO> productDTOS=products.stream()
                    .map(product->modelMapper.map(product,ProductDTO.class))
                    .toList();


            ProductResponse response=new ProductResponse();
            response.setContent(productDTOS);
            response.setPageNumber(pageProducts.getNumber());
            response.setPageSize(pageProducts.getSize());
            response.setTotalPages(pageProducts.getTotalElements());
            response.setTotalPages((long) pageProducts.getTotalPages());
            response.setLastPage(pageProducts.isLast());
            return response;


        }

        public ProductResponse getAllProductsByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
            Sort soryByandOrder=sortOrder.equalsIgnoreCase("asc")?
                    Sort.by(sortByProduct).ascending():
                    Sort.by(sortByProduct).descending();
            Pageable pageDetails= PageRequest.of(pageNumber,pageSize,soryByandOrder);
            Page<Product> pageProducts=productRepository.findByProductNameLikeIgnoreCase('%'+keyword+'%',pageDetails);
            List<Product> product1=pageProducts.getContent();
            List<ProductDTO> productDTOS=product1.stream()
                    .map(product->modelMapper.map(product,ProductDTO.class))
                    .toList();




            ProductResponse response=new ProductResponse();
            response.setContent(productDTOS);
            response.setContent(productDTOS);
            response.setPageNumber(pageProducts.getNumber());
            response.setPageSize(pageProducts.getSize());
            response.setTotalPages(pageProducts.getTotalElements());
            response.setTotalPages((long) pageProducts.getTotalPages());
            response.setLastPage(pageProducts.isLast());
            return response;

        }

        public ProductDTO updateProduct(ProductDTO productDTO, Long productid) {
            Product product=modelMapper.map(productDTO,Product.class);
            Product exist=productRepository.findById(productid).orElseThrow(()->
                    new ResourceNotFoundException("Product","productid",String.valueOf(productid)));
            exist.setProductName(product.getProductName());
            exist.setDescription(product.getDescription());
            exist.setQuantity(product.getQuantity());
            exist.setDiscount(product.getDiscount());
            exist.setPrice(product.getDiscount());
            double specialPrice=product.getPrice()-(product.getDiscount()*0.01 * product.getPrice());

            exist.setSpecialprice(specialPrice);
            Product saved=productRepository.save(exist);
            return modelMapper.map(saved,ProductDTO.class);



        }

        public ProductDTO deleteProduct(Long productid) {
            Product exist=productRepository.findById(productid).orElseThrow(()->
                    new ResourceNotFoundException("Product","productid",String.valueOf(productid)));
       productRepository.delete(exist);
           return modelMapper.map(exist, ProductDTO.class);

        }

        public ProductDTO updateProductByImage(Long productid, MultipartFile image) throws IOException {
            Product product=productRepository.findById(productid).orElseThrow(()->
                    new ResourceNotFoundException("Product","productid",String.valueOf(productid)));

            String fileName=fileService.uploadImage(path,image);

            product.setImage(fileName);
            Product savedProduct=productRepository.save(product);
            return modelMapper.map(savedProduct, ProductDTO.class);


        }



    }
