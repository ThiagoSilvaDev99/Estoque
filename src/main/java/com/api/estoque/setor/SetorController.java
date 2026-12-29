package com.api.estoque.setor;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/setores")
public class SetorController {

    private final SetorService setorService;

    @GetMapping
    public ResponseEntity<List<SetorResponseDTO>> getAllSetores() {
        return ResponseEntity.ok(setorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> getSetorById(@PathVariable UUID id) {
        return ResponseEntity.ok(setorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<SetorResponseDTO> createSetor(@RequestBody @Valid SetorCreateDTO dto, UriComponentsBuilder uriBuilder){

        SetorResponseDTO newSetor = setorService.createSetor(dto);

        URI location = uriBuilder.path("/setores/{id}")
                .buildAndExpand(newSetor.id())
                .toUri();

        return ResponseEntity.created(location).body(newSetor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> updateSetor(@PathVariable UUID id, @RequestBody @Valid SetorUpdateDTO dto){
        SetorResponseDTO updatedSetor = setorService.updateSetor(id, dto);
        return ResponseEntity.ok(updatedSetor);
    }
}
