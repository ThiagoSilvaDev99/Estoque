package com.api.estoque.setor;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Objeto de transferência de dados para criação de um Setor")
public record SetorCreateDTO(

        @Size(max = 100)
        @NotBlank(message = "Nome é obrigatório")
        @Schema(description = "Nome do setor", example = "Vendas")
        String nome
) {
}
