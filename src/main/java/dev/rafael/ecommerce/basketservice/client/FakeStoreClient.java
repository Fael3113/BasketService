package dev.rafael.ecommerce.basketservice.client;

import dev.rafael.ecommerce.basketservice.client.response.FakeStoreProductResponse;
import dev.rafael.ecommerce.basketservice.exceptions.CustomErrorDecoder;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "FakeStore", url ="https://fakestoreapi.com", configuration = { CustomErrorDecoder.class})
public interface FakeStoreClient {

	@GetMapping("/products")
	List<FakeStoreProductResponse> getAll();

	@GetMapping("/products/{id}")
	FakeStoreProductResponse getById(@PathVariable("id") Long id);
}
