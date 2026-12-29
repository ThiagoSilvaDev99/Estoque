package com.api.estoque.setor;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Objeto de transferência de dados contendo os detalhes de um Setor")
public record SetorResponseDTO(

        @Schema(description = "ID único do setor", example = "123e4567-e89b-12d3-a456-426614174000")
        UUID id,

        @Schema(description = "Nome do setor", example = "Vendas")
        String nome
) {
}
