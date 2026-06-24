package com.myspringbootapp.store.controllers;

import com.myspringbootapp.store.dto.ProductDto;
import com.myspringbootapp.store.dto.RegisterProduct;
import com.myspringbootapp.store.entities.Product;
import com.myspringbootapp.store.mapper.ProductMapper;
import com.myspringbootapp.store.repositories.CategoryRepository;
import com.myspringbootapp.store.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor

@Getter
@Setter
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @GetMapping
    public List<ProductDto> getProducts(@RequestParam(name = "categoryId",required = false) Byte categoryId)
    {
        List<Product> products;
        if (categoryId != null){
           products= productRepository.findByCategoryId(categoryId);
        }
        else {
            products= productRepository.findAll();
        }

        return products.stream().map(productMapper::toDto).toList();
    }

    @PostMapping("/createProduct")
    public ResponseEntity<RegisterProduct> createProduct(@RequestBody RegisterProduct product) {

        var category=categoryRepository.findById(product.getCategoryId());
        if(category==null){
            ResponseEntity.badRequest().build();
        }
        var productEntity=productMapper.toProduct(product);
        productEntity.setCategory(category.get());
        productRepository.save(productEntity);
        return ResponseEntity.ok(product);
    }

    @PutMapping("/updateProduct/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto product) {

        var existingProduct=productRepository.findById(id).orElse(
                null
        );
        if(existingProduct==null){
            ResponseEntity.badRequest().build();
        }

        productMapper.update(product,existingProduct);
        productRepository.save(existingProduct);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/deleteProduct/{id}")
    public ResponseEntity<ProductDto> deleteProduct(@PathVariable Long id) {

        var existingProduct=productRepository.findById(id).orElse(
                null
        );
        if(existingProduct==null){
            ResponseEntity.badRequest().build();
        }

        //productMapper.update(product,existingProduct);
        productRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
