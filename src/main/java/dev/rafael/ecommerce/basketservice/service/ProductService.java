package dev.rafael.ecommerce.basketservice.service;

import dev.rafael.ecommerce.basketservice.client.FakeStoreClient;
import dev.rafael.ecommerce.basketservice.client.response.FakeStoreProductResponse;
import dev.rafael.ecommerce.basketservice.exceptions.DataNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

	private final FakeStoreClient fakeStoreClient;

	@Cacheable(value = "products")
	public List<FakeStoreProductResponse> getAll(){
		log.info("Getting all products");
		return fakeStoreClient.getAll();
	}

	@Cacheable(value = "product", key = "#productId")
	public FakeStoreProductResponse getById(Long productId){
		log.info("Getting product by id: {}", productId);
		return Optional.ofNullable(fakeStoreClient.getById(productId))
				.orElseThrow(() -> new DataNotFoundException("Product not found"));
	}

}
