package com.api.atas_reuniao.controller;

import com.api.atas_reuniao.dto.request.FuncionarioRequest;
import com.api.atas_reuniao.dto.response.FuncionarioResponse;
import com.api.atas_reuniao.entity.Funcionario;
import com.api.atas_reuniao.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/api/funcionario")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService){this.funcionarioService = funcionarioService;}

    @PostMapping
    public ResponseEntity<FuncionarioResponse> criarFuncionario(@Valid @RequestBody FuncionarioRequest request){
       FuncionarioResponse funcionario = funcionarioService.criar(request);

       URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(funcionario.id()).toUri();

       return ResponseEntity.created(uri).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<FuncionarioResponse>> listarFuncionarioSetor(Long setorId){
        return ResponseEntity.ok(funcionarioService.listar(setorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponse> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(funcionarioService.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioResponse> atualizarFuncionario(@PathVariable Long id, @Valid @RequestBody FuncionarioRequest request){
        return ResponseEntity.ok(funcionarioService.atualizar(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<FuncionarioResponse> desabilitarFuncionario(@PathVariable Long id){
        funcionarioService.desabilitar(id);
        return ResponseEntity.noContent().build();
    }
}