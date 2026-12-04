package dev.rafael.ecommerce.basketservice.client;

import dev.rafael.ecommerce.basketservice.client.response.FakeStoreProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "FakeStore", url ="https://fakestoreapi.com")
public interface FakeStoreClient {

	@GetMapping("/products")
	List<FakeStoreProductResponse> getAllProducts();

	@GetMapping("/products/{id}")
	FakeStoreProductResponse getProductById(@PathVariable("id") Long id);
}
