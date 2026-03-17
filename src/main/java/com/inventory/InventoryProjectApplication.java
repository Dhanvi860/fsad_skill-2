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
	CommandLineRunner run(ProductRepository repo){
	    return args -> {

	        repo.save(new Product("Laptop","Electronics",55000,5));
	        repo.save(new Product("Mobile","Electronics",25000,10));
	        repo.save(new Product("Mouse","Accessories",500,25));
	        repo.save(new Product("Keyboard","Accessories",1500,15));
	        repo.save(new Product("Monitor","Electronics",12000,6));
	        repo.save(new Product("Printer","Electronics",8000,4));
	        repo.save(new Product("USB","Accessories",300,30));
	        repo.save(new Product("Tablet","Electronics",20000,7));

	    

		};
	}

}