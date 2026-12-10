package dev.rafael.ecommerce.basketservice.docs;

import dev.rafael.ecommerce.basketservice.client.response.FakeStoreProductResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Tag(
	name = "Products",
	description = "Endpoints responsáveis por listar os produtos da API externa"
)
public interface ProductControllerDoc {

	@Operation(
			summary = "Listar produtos",
			description = "Rota responsável por realizar a busca e retorno dos produtos"
	)
	@ApiResponse(responseCode = "200", description = "Todos os produtos encontrados")
	ResponseEntity<List<FakeStoreProductResponse>> getAll();

	@Operation(
			summary = "Listar produto por id",
			description = "Rota responsável por realizar a busca especifica de um produto"
	)
	@ApiResponse(responseCode = "200", description = "Produto especifíco encontrado")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Produto procurado não encontrado")
	ResponseEntity<FakeStoreProductResponse> getById(@PathVariable Long id);
}
