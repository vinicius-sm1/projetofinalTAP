package com.projetointegrador.atividade.controllers;

import com.projetointegrador.atividade.services.CalculoService;
import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.projetointegrador.atividade.dtos.CalculoResponse;
import com.projetointegrador.atividade.dtos.PadraoRequest;
import com.projetointegrador.atividade.dtos.PadraoResponse;
import com.projetointegrador.atividade.services.PadraoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/padroes")
public class PadraoController {

    private final CalculoService calculoService;
    @Autowired
    private PadraoService service;

    PadraoController(CalculoService calculoService) {
        this.calculoService = calculoService;
    }

    @GetMapping
    public ResponseEntity<List<PadraoResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<PadraoResponse> getById(@PathVariable long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<PadraoResponse> save(@Valid @RequestBody PadraoRequest request) {
        PadraoResponse p = service.save(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(p.id())
                .toUri();

        return ResponseEntity.created(location).body(p);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> update(@PathVariable long id,
                                       @Valid @RequestBody PadraoRequest request) {
        service.update(request, id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("{id}/calculos")
    public ResponseEntity<List<CalculoResponse>> getCalculos(@PathVariable long id) {
        return ResponseEntity.ok(calculoService.findByPadraoId(id));
    }
}