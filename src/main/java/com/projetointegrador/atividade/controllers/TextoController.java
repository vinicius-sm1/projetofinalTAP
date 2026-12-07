package com.projetointegrador.atividade.controllers;

import com.projetointegrador.atividade.services.CalculoService;
import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.projetointegrador.atividade.dtos.CalculoResponse;
import com.projetointegrador.atividade.dtos.TextoRequest;
import com.projetointegrador.atividade.dtos.TextoResponse;
import com.projetointegrador.atividade.services.TextoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/textos")
public class TextoController {

    private final CalculoService calculoService;
    @Autowired
    private TextoService service;

    TextoController(CalculoService calculoService) {
        this.calculoService = calculoService;
    }

    @GetMapping
    public ResponseEntity<List<TextoResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<TextoResponse> getById(@PathVariable long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<TextoResponse> save(@Valid @RequestBody TextoRequest request) {
        TextoResponse t = service.save(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(t.id())
                .toUri();

        return ResponseEntity.created(location).body(t);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> update(@PathVariable long id,
                                       @Valid @RequestBody TextoRequest request) {
        service.update(request, id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("{id}/calculos")
    public ResponseEntity<List<CalculoResponse>> getCalculos(@PathVariable long id) {
        return ResponseEntity.ok(calculoService.findByTextoId(id));
    }
}