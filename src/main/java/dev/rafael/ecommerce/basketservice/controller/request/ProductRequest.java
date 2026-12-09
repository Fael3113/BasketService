package dev.rafael.ecommerce.basketservice.controller.request;

import lombok.Builder;

public record ProductRequest(Long id,
                             Integer quantity) {
}
