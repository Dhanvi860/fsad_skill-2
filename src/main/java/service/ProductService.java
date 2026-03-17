package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import entity.Product;
import repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    // Price ascending
    public List<Product> sortPriceAsc(){
        return repo.findAll(Sort.by(Sort.Direction.ASC,"price"));
    }

    // Price descending
    public List<Product> sortPriceDesc(){
        return repo.findAll(Sort.by(Sort.Direction.DESC,"price"));
    }

    // Quantity highest first
    public List<Product> sortQuantity(){
        return repo.findAll(Sort.by(Sort.Direction.DESC,"quantity"));
    }

    // First 3 products
    public List<Product> firstThree(){
        return repo.findAll().subList(0,3);
    }

    // Next 3 products
    public List<Product> nextThree(){
        return repo.findAll().subList(3,6);
    }

}