package dev.rafael.ecommerce.basketservice.service;

import dev.rafael.ecommerce.basketservice.client.FakeStoreClient;
import dev.rafael.ecommerce.basketservice.client.response.FakeStoreProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final FakeStoreClient fakeStoreClient;

	public List<FakeStoreProductResponse> getAllProducts(){
		return fakeStoreClient.getAllProducts();
	}

	public FakeStoreProductResponse getProductById(Long id){
		return fakeStoreClient.getProductById(id);
	}

}
