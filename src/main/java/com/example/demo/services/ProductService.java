package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entities.Category;
import com.example.demo.entities.Product;
import com.example.demo.entities.ProductImage;
import com.example.demo.repos.CategoryRepository;
import com.example.demo.repos.ProductImageRepository;
import com.example.demo.repos.ProductRepository;

@Service
public class ProductService {
	
	
	private final ProductRepository productRepository;
    private final ProductImageRepository productImageRepository;
    private final CategoryRepository categoryRepository;

    // Constructor Injection (Best Practice)
    public ProductService(ProductRepository productRepository,
                          ProductImageRepository productImageRepository,
                          CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.productImageRepository = productImageRepository;
        this.categoryRepository = categoryRepository;
    }

    // Get products by category name
    public List<Product> getProductsByCategory(String categoryName) {

        if (categoryName != null && !categoryName.isEmpty()) {

            Optional<Category> categoryOpt =
                    categoryRepository.findByCategoryName(categoryName);

            if (categoryOpt.isPresent()) {
                Category category = categoryOpt.get();
                return productRepository
                        .findByCategory_CategoryId(category.getCategoryId());
            } else {
                throw new RuntimeException("Category not found: " + categoryName);
            }

        } else {
            return productRepository.findAll();
        }
        
    }
    
 // Get image URLs by product ID
    public List<String> getProductImages(Integer productId) {

        List<ProductImage> productImages =
                productImageRepository.findByProduct_ProductId(productId);

        List<String> imageUrls = new ArrayList<>();

        for (ProductImage image : productImages) {
            imageUrls.add(image.getImageUrl());
        }

        return imageUrls;
    }
}
