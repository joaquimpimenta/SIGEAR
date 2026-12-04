package com.api.atas_reuniao.service;

import com.api.atas_reuniao.dto.request.SetorRequest;
import com.api.atas_reuniao.dto.response.SetorResponse;
import com.api.atas_reuniao.entity.Setor;
import com.api.atas_reuniao.mapper.SetorMapper;
import com.api.atas_reuniao.repository.FuncionarioRepository;
import com.api.atas_reuniao.repository.SetorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// serve para gerenciar transações de banco de dados de forma automática


// falta fazer as validações

@Service
public class SetorService {

    private final SetorRepository setorRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final SetorMapper setorMapper;

    public SetorService(SetorRepository setorRepository, FuncionarioRepository funcionarioRepository, SetorMapper setorMapper) {
        this.setorRepository = setorRepository;
        this.funcionarioRepository = funcionarioRepository;
        this.setorMapper = setorMapper;
    }

    @Transactional(readOnly = true)
    public List<SetorResponse> listar(){
        return setorMapper.toResponseList(setorRepository.findByAtivoTrueOrderBySiglaAsc());
    }

    @Transactional(readOnly = true)
    public SetorResponse buscar(Long id){
        return setorMapper.toResponse(buscarSetor(id));
    }

    @Transactional
    public SetorResponse criar(SetorRequest request){
        return setorMapper.toResponse(setorRepository.save(setorMapper.toEntity(request)));
    }

    @Transactional
    public SetorResponse atualizar(Long id, SetorRequest request){
        Setor setor = buscarSetor(id);

        setor.setSigla(request.sigla());
        setor.setNome(request.nome());

        return setorMapper.toResponse(setor);
    }

    @Transactional
    public void desativarSetor(Long id){
        Setor setor = buscarSetor(id);
        setor.setAtivo(false);
    }

    private Setor buscarSetor(Long id) {
        return setorRepository.findById(id).orElseThrow(() -> new RuntimeException("Setor não encontrado"));
    }
}
