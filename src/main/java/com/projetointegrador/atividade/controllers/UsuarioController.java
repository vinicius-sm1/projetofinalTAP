package com.projetointegrador.atividade.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.projetointegrador.atividade.dtos.CalculoResponse;
import com.projetointegrador.atividade.dtos.PadraoResponse;
import com.projetointegrador.atividade.dtos.TextoResponse;
import com.projetointegrador.atividade.dtos.UsuarioRequest;
import com.projetointegrador.atividade.dtos.UsuarioResponse;
import com.projetointegrador.atividade.entities.Usuario;
import com.projetointegrador.atividade.services.PadraoService;
import com.projetointegrador.atividade.services.TextoService;
import com.projetointegrador.atividade.services.UsuarioService;
import com.projetointegrador.atividade.services.CalculoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final CalculoService calculoService;
    @Autowired
    private UsuarioService service;
    
    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<UsuarioResponse> getById(@PathVariable long id){
        return ResponseEntity.ok(service.findById(id));
    }
    
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> save(@Valid @RequestBody UsuarioRequest usuario)
    {
        UsuarioResponse u = service.save(usuario);
       
        URI location = ServletUriComponentsBuilder
                       .fromCurrentRequest()
                       .path("/{id}")
                       .buildAndExpand(u.id())
                       .toUri();
        
        return ResponseEntity.created(location).body(u);


    }

    @PutMapping("{id}")
    public ResponseEntity<Void> update(@PathVariable long id,
                                       @Valid  @RequestBody UsuarioRequest usuario)
    {
            service.update(usuario, id);
            return ResponseEntity.noContent().build();
    }

    @Autowired
    private PadraoService padraoService;

    @GetMapping("{id}/padroes")
    public ResponseEntity<List<PadraoResponse>> getPadroes(@PathVariable long id) {
        return ResponseEntity.ok(padraoService.findByUsuarioId(id));
    }

    @Autowired
    private TextoService textoService;

    UsuarioController(CalculoService calculoService) {
        this.calculoService = calculoService;
    }

    @GetMapping("{id}/textos")
    public ResponseEntity<List<TextoResponse>> getTextos(@PathVariable long id) {
        return ResponseEntity.ok(textoService.findByUsuarioId(id));
    }

    @GetMapping("{id}/calculos")
    public ResponseEntity<List<CalculoResponse>> getCalculos(@PathVariable long id) {
        return ResponseEntity.ok(calculoService.findByUsuarioId(id));
    }


}


