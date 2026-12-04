package com.api.atas_reuniao.controller;

import com.api.atas_reuniao.dto.request.SetorRequest;
import com.api.atas_reuniao.dto.response.SetorResponse;
import com.api.atas_reuniao.entity.Setor;
import com.api.atas_reuniao.service.SetorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/api/setor")
public class SetorController {

    private final SetorService setorService;

    public SetorController(SetorService setorService) {
        this.setorService = setorService;
    }

    @PostMapping
    public ResponseEntity <SetorResponse> criarSetor(@Valid @RequestBody SetorRequest request){
        SetorResponse setor = setorService.criar(request);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(setor.id()).toUri();

        return ResponseEntity.created(uri).build();
    }

    @GetMapping
    public ResponseEntity <List<SetorResponse>> listarTodos(){
        return ResponseEntity.ok(setorService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity <SetorResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(setorService.buscar(id));
    }

    @PutMapping("/{id")
    public ResponseEntity<SetorResponse> atualizarSetor(@PathVariable Long id, @Valid @RequestBody SetorRequest request){
        return ResponseEntity.ok(setorService.atualizar(id, request));
    }

    @PatchMapping ("/{id}")
    public ResponseEntity<SetorResponse> desabilitarSetor(@PathVariable Long id){
        setorService.desativarSetor(id);
        return ResponseEntity.noContent().build();
    }

}
