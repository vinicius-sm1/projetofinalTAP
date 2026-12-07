package com.projetointegrador.atividade.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.projetointegrador.atividade.dtos.CalculoRequest;
import com.projetointegrador.atividade.dtos.CalculoResponse;
import com.projetointegrador.atividade.services.CalculoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/calculos")
public class CalculoController {

    @Autowired
    private CalculoService service;

    @GetMapping
    public ResponseEntity<List<CalculoResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<CalculoResponse> getById(@PathVariable long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<CalculoResponse> save(@Valid @RequestBody CalculoRequest request) {
        CalculoResponse c = service.save(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(c.id())
                .toUri();

        return ResponseEntity.created(location).body(c);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> update(@PathVariable long id,
                                       @Valid @RequestBody CalculoRequest request) {
        service.update(request, id);
        return ResponseEntity.noContent().build();
    }
}