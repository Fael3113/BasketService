package dev.rafael.ecommerce.basketservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;

public class OpenApiConfig {

	@Bean
	public OpenAPI apiInfo(){
		return new OpenAPI()
				.info(new Info()
					.title("Basket Service")
					.description("Api que emula comportamento de um carrinho de compras de um ecommerce")
					.version("1.0")
				);
	}
}
