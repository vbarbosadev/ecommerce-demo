package ecom.demo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.Map;

// Também virou um record. Mais limpo e imutável por padrão.
// @JsonInclude(JsonInclude.Include.NON_NULL) é útil para não mostrar campos nulos no JSON de resposta.
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProdutoDTO(
        Long id,

        @NotBlank(message = "O nome do produto é obrigatório")
        String nome,

        String descricao,

        @NotBlank(message = "O SKU do produto é obrigatório")
        String sku,

        @NotNull(message = "O preço é obrigatório")
        @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero")
        BigDecimal preco,

        @NotNull(message = "O ID da categoria é obrigatório")
        Long categoriaId,

        // Este campo será populado apenas na resposta, não na criação.
        String nomeCategoria,

        Map<String, String> atributos
) {}