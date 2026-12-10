package dev.rafael.ecommerce.basketservice.controller.request;

import dev.rafael.ecommerce.basketservice.entity.PaymentMethod;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {
	private PaymentMethod paymentMethod;
}
