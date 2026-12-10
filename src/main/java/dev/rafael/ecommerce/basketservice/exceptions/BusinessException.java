package dev.rafael.ecommerce.basketservice.exceptions;

public class BusinessException extends RuntimeException {
	public BusinessException(String message) {
		super(message);
	}
}
