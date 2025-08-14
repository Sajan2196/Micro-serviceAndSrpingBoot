package com.JPA.timestamp;

import com.JPA.timestamp.Model.Product;
import com.JPA.timestamp.Repo.ProductRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class TimestampApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(TimestampApplication.class, args);
		ProductRepository productRepository = context.getBean(ProductRepository.class);

		Product product = new Product();

		product.setPid(2);
		product.setPname("Laptop");
		product.setPrice(10000.00);

		productRepository.save(product);
		System.out.println("Product saved successfully");
	}

}
