package dev.rafael.ecommerce.basketservice.service;

import dev.rafael.ecommerce.basketservice.client.FakeStoreClient;
import dev.rafael.ecommerce.basketservice.client.response.FakeStoreProductResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

	private final FakeStoreClient fakeStoreClient;

	@Cacheable(value = "products")
	public List<FakeStoreProductResponse> getAllProducts(){
		log.info("Getting all products");
		return fakeStoreClient.getAllProducts();
	}

	@Cacheable(value = "product", key = "#productId")
	public FakeStoreProductResponse getProductById(Long productId){
		log.info("Getting product by id: {}", productId);
		return fakeStoreClient.getProductById(productId);
	}

}
