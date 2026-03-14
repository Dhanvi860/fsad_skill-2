package controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import entity.Product;
import repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepository repo;

    // Insert product
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        return repo.save(product);
    }

    // Get all products
    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // Update product
    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {

        Product p = repo.findById(id).orElse(null);

        if (p != null) {
            p.setPrice(product.getPrice());
            p.setQuantity(product.getQuantity());
            repo.save(p);
        }

        return p;
    }

    // Delete product
    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

        repo.deleteById(id);

        return "Product deleted successfully";
    }
}