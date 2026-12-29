package com.api.estoque.setor;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Objeto de transferência de dados para mudança de nome do setor")
public record SetorUpdateDTO(

        @Size(max = 100)
        @NotBlank(message = "Nome é obrigatório")
        @Schema(description = "Novo nome do Setor", example = "Cobrança")
        String nome
) {
}
