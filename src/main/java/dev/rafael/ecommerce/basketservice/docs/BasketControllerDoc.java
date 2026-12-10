package dev.rafael.ecommerce.basketservice.docs;

import dev.rafael.ecommerce.basketservice.controller.request.BasketRequest;
import dev.rafael.ecommerce.basketservice.controller.request.PaymentRequest;
import dev.rafael.ecommerce.basketservice.entity.Basket;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Tag(
	name = "Basket",
	description = "Endpoints responsáveis por listar os carrinhos da API"
)
public interface BasketControllerDoc {

	@Operation(
			summary = "Listar baskets",
			description = "Rota responsável por realizar a busca e retorno dos carrinhos"
	)
	@ApiResponse(responseCode = "200", description = "Todos os carrinhos encontrados")
	ResponseEntity<List<Basket>> getAllBasket();

	@Operation(
			summary = "Listar basket por id",
			description = "Rota responsável por realizar a busca especifica de um carrinho"
	)
	@ApiResponse(responseCode = "200", description = "Carrinho especifíco encontrado")
	@ApiResponse(responseCode = "404", description = "Carrinho procurado não encontrado")
	ResponseEntity<Basket> getById(@PathVariable String id);

	@Operation(
			summary = "Adicionar basket",
			description = "Rota responsável por adicionar novos carrinhos"
	)
	@ApiResponse(responseCode = "201", description = "Carrinho adicionado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição/Carrinho já existente")
	ResponseEntity<Basket> create(@RequestBody BasketRequest request);

	@Operation(
			summary = "Atualizar basket",
			description = "Rota responsável por adicionar/remover produtos do carrinho existente"
	)
	@ApiResponse(responseCode = "200", description = "Carrinho atualizado com sucesso")
	@ApiResponse(responseCode = "404", description = "Carrinho não encontrado")
	public ResponseEntity<Basket> update(@PathVariable String id, @RequestBody BasketRequest request);

	@Operation(
			summary = "Pagar basket",
			description = "Rota responsável por mudar o estado do carrinho como pago"
	)
	@ApiResponse(responseCode = "200", description = "Carrinho pago com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Carrinho não encontrado")
	public ResponseEntity<Basket> pay(@PathVariable String id, @RequestBody PaymentRequest request);

	@Operation(
			summary = "Apagar basket",
			description = "Rota responsável por deletar carrinho"
	)
	@ApiResponse(responseCode = "200", description = "Carrinho deletado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Carrinho não encontrado")
	public ResponseEntity<Void> delete(@PathVariable String id);
}
