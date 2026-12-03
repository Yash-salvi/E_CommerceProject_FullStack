package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.models.Product;
import com.example.demo.models.ProductSpecification;
import com.example.demo.repositories.ProductRepository;
@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> saveProducts(List<Product> products) {
        return repository.saveAll(products);
    }

    public List<String> getAllCategories() {
        return repository.finalDistinctCategories();
    }

    public List<Product> searchProductsByCriteria(
            String category,
            String name,
            Integer maxPrice,
            String sortDirection) {

        Specification<Product> spec = Specification.unrestricted();

        if(category != null && !category.isBlank()) {
            spec = spec.and(ProductSpecification.hascategory(category));
        }

        if(name != null && !name.isBlank()) {
            spec = spec.and(ProductSpecification.containingName(name));
        }

        if(maxPrice != null) {
            spec = spec.and(ProductSpecification.priceLessThan(maxPrice));
        }

        Sort sort = Sort.unsorted();

        if(sortDirection != null) {
            Sort.Direction dir =
                sortDirection.equalsIgnoreCase("desc")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

            sort = Sort.by(new Sort.Order(dir, "price"));
        }

        return repository.findAll(spec, sort);
    }

    // ADD THIS METHOD
    public void deleteProduct(int id) {
        repository.deleteById(id);
    }
}