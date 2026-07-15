package com.anurag.productlist;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
@OpenAPIDefinition(
		info=@Info(
				title = "Product Service Api Documentation",
				description = "Product service Api",
				version = "v1",
				contact = @Contact(
						name="Anurag Rawat",
						email = "anuragrawat9294@gmail.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "sharepoint api document url",
				url="example.com"
		)
)
public class ProductlistApplication {

	public static void main(String[] args) {

//		ApplicationContext context= SpringApplication.run(ProductlistApplication.class, args);
//		MyApp myApp=context.getBean(MyApp.class);
//		myApp.run();
		SpringApplication.run(ProductlistApplication.class, args);
	}

}
