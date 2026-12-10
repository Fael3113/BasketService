package dev.rafael.ecommerce.basketservice.service;

import dev.rafael.ecommerce.basketservice.client.response.FakeStoreProductResponse;
import dev.rafael.ecommerce.basketservice.controller.request.BasketRequest;
import dev.rafael.ecommerce.basketservice.controller.request.PaymentRequest;
import dev.rafael.ecommerce.basketservice.entity.Basket;
import dev.rafael.ecommerce.basketservice.entity.Product;
import dev.rafael.ecommerce.basketservice.entity.Status;
import dev.rafael.ecommerce.basketservice.repository.BasketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BasketService {

	private final BasketRepository basketRepository;
	private final ProductService productService;

	public Basket getById(String id) {
		return basketRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Basket Not Found"));
	}

	public Basket create(BasketRequest request){

		basketRepository.findByClientAndStatus(request.clientId(), Status.OPEN)
			.ifPresent(basket -> {
				throw new RuntimeException("Basket already exists");
			});

		List<Product> products = new ArrayList<>();

		request.products().forEach(productRequest -> {
			FakeStoreProductResponse fakeStoreProductResponse = productService.getProductById(productRequest.id());

			products.add(Product.builder()
					.id(fakeStoreProductResponse.id())
					.title(fakeStoreProductResponse.title())
					.price(fakeStoreProductResponse.price())
					.quantity(productRequest.quantity())
					.build());
		});

		Basket basket = Basket.builder()
				.client(request.clientId())
				.status(Status.OPEN)
				.products(products)
				.build();

		basket.calculateTotalPrice();

		return basketRepository.save(basket);
	};

	public Basket update (String id, BasketRequest request){
		Basket savedBasket = getById(id);
		List<Product> products = new ArrayList<>();

		request.products().forEach(productRequest -> {
			FakeStoreProductResponse fakeStoreProductResponse = productService.getProductById(productRequest.id());
			products.add(Product.builder()
					.id(fakeStoreProductResponse.id())
					.title(fakeStoreProductResponse.title())
					.price(fakeStoreProductResponse.price())
					.quantity(productRequest.quantity())
					.build());
		});
		savedBasket.setProducts(products);
		savedBasket.calculateTotalPrice();
		return basketRepository.save(savedBasket);
	}

	public Basket pay(String id, PaymentRequest request) {
		Basket savedBasket = getById(id);
		savedBasket.setPaymentMethod(request.getPaymentMethod());
		savedBasket.setStatus(Status.SOLD);
		return basketRepository.save(savedBasket);
	}

	public void deleteById(String id) {
		basketRepository.deleteById(id);
	}

}
