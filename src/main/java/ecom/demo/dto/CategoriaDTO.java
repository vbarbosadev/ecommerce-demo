package ecom.demo.dto;

import jakarta.validation.constraints.NotBlank;

// A classe inteira se resume a esta linha!
public record CategoriaDTO(
        Long id,

        @NotBlank(message = "O nome da categoria é obrigatório")
        String nome
) {}