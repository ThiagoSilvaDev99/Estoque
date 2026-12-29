package com.api.estoque.setor;

import com.api.estoque.shared.util.NameNormalizer;
import com.api.estoque.shared.exception.BusinessValidationException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "setor")
public class Setor {

    @Id
    @UuidGenerator
    @Column(name = "id")
    private UUID id;

    @NotBlank
    @Column(name = "nome")
    private String nome;

    private Setor(String nome) {
        this.nome = nome;
    }

    public static Setor create(String nome){

        String nomeNormalizado = NameNormalizer.normalize(nome);

        if(nomeNormalizado == null || nomeNormalizado.isBlank()){
            throw new BusinessValidationException("O nome do setor não pode estar vazio");
        }

        return new Setor(nomeNormalizado);
    }

    public void atualizarNome(String nome){

        String nomeNormalizado = NameNormalizer.normalize(nome);

        if(nomeNormalizado== null || nomeNormalizado.isBlank()){
            throw new BusinessValidationException("O nome do setor não pode estar vazio");
        }

        this.nome = nomeNormalizado;
    }
}
