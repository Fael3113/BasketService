package dev.rafael.ecommerce.basketservice.controller;

import dev.rafael.ecommerce.basketservice.client.response.FakeStoreProductResponse;
import dev.rafael.ecommerce.basketservice.docs.ProductControllerDoc;
import dev.rafael.ecommerce.basketservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController implements ProductControllerDoc {

	private final ProductService productService;

	@GetMapping
	public ResponseEntity<List<FakeStoreProductResponse>> getAll(){
		return ResponseEntity.ok(productService.getAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<FakeStoreProductResponse> getById(@PathVariable Long id){
		return ResponseEntity.ok(productService.getById(id));
	}

}
