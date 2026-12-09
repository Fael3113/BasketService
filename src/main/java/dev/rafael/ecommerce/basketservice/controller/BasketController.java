package dev.rafael.ecommerce.basketservice.controller;

import dev.rafael.ecommerce.basketservice.controller.request.BasketRequest;
import dev.rafael.ecommerce.basketservice.entity.Basket;
import dev.rafael.ecommerce.basketservice.repository.BasketRepository;
import dev.rafael.ecommerce.basketservice.service.BasketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/basket")
@RequiredArgsConstructor
public class BasketController {

	private final BasketService basketService;

	@GetMapping("/{id}")
	public ResponseEntity<Basket> getById(@PathVariable String id) {
		return ResponseEntity.ok(basketService.getById(id));
	}

	@PostMapping
	public ResponseEntity<Basket> create(@RequestBody BasketRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(basketService.create(request));
	}
}
