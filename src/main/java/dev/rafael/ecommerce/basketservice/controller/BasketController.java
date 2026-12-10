package dev.rafael.ecommerce.basketservice.controller;

import dev.rafael.ecommerce.basketservice.controller.request.BasketRequest;
import dev.rafael.ecommerce.basketservice.controller.request.PaymentRequest;
import dev.rafael.ecommerce.basketservice.docs.BasketControllerDoc;
import dev.rafael.ecommerce.basketservice.entity.Basket;
import dev.rafael.ecommerce.basketservice.service.BasketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/basket")
@RequiredArgsConstructor
public class BasketController implements BasketControllerDoc {

	private final BasketService basketService;

	@GetMapping
	public ResponseEntity<List<Basket>> getAllBasket(){
		return ResponseEntity.ok(basketService.getAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Basket> getById(@PathVariable String id) {
		return ResponseEntity.ok(basketService.getById(id));
	}

	@PostMapping
	public ResponseEntity<Basket> create(@RequestBody BasketRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(basketService.create(request));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Basket> update(@PathVariable String id, @RequestBody BasketRequest request) {
		return ResponseEntity.ok(basketService.update(id, request));
	}

	@PutMapping("/{id}/payment")
	public ResponseEntity<Basket> pay(@PathVariable String id, @RequestBody PaymentRequest request) {
		return ResponseEntity.ok(basketService.pay(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable String id) {
		basketService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
