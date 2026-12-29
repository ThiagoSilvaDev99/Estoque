package com.api.estoque.setor;

import com.api.estoque.shared.exception.ResourceAlreadyExistsException;
import com.api.estoque.shared.exception.ResourceNotFoundException;
import com.api.estoque.shared.util.NameNormalizer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SetorService {

    private final SetorRepository setorRepository;

    @Transactional(readOnly = true)
    public List<SetorResponseDTO>  findAll() {

        List<Setor> setores = setorRepository.findAll();

        return setores.stream().map(this::convertToDTO).toList();
    }

    @Transactional(readOnly = true)
    public SetorResponseDTO findById(UUID id){

        return convertToDTO(findSetorById(id));
    }

    @Transactional
    public SetorResponseDTO createSetor(SetorCreateDTO dto){

        boolean existSetor = setorRepository.existsByNomeIgnoreCase(NameNormalizer.normalize(dto.nome()));
        if(existSetor){
            throw new ResourceAlreadyExistsException("O Setor já existe!");
        }

        Setor newSetor = convertToEntity(dto);
        newSetor = setorRepository.save(newSetor);
        return convertToDTO(newSetor);
    }

    @Transactional
    public SetorResponseDTO updateSetor(UUID id, SetorUpdateDTO dto){
        Setor setor = findSetorById(id);

        setor.atualizarNome(dto.nome());
        return convertToDTO(setor);
    }

    private Setor findSetorById(UUID id){
        return setorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Setor não encontrado"));
    }

    private Setor convertToEntity(SetorCreateDTO dto){

        if (dto == null){
            return null;
        }

        return Setor.create(dto.nome());
    }

    private SetorResponseDTO convertToDTO (Setor obj) {

        if (obj == null) {
            return null;
        }

        return new SetorResponseDTO(obj.getId(), obj.getNome());
    }
}
