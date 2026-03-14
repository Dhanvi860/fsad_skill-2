package com.inventory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import entity.Product;
import repository.ProductRepository;

@SpringBootApplication
public class InventoryProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryProjectApplication.class, args);
	}

	@Bean
	CommandLineRunner run(ProductRepository repo) {
		return args -> {

			// Insert sample products
			repo.save(new Product("Laptop","Electronics",55000,5));
			repo.save(new Product("Mobile","Electronics",25000,10));
			repo.save(new Product("Mouse","Accessories",500,25));

			System.out.println("Sample products inserted successfully!");

		};
	}

}