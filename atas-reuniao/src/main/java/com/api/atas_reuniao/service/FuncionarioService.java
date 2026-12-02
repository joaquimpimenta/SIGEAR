package com.api.atas_reuniao.service;

import com.api.atas_reuniao.dto.request.FuncionarioRequest;
import com.api.atas_reuniao.dto.response.FuncionarioResponse;
import com.api.atas_reuniao.entity.Funcionario;
import com.api.atas_reuniao.entity.Setor;
import com.api.atas_reuniao.mapper.FuncionarioMapper;
import com.api.atas_reuniao.repository.FuncionarioRepository;
import com.api.atas_reuniao.repository.SetorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final SetorRepository setorRepository;
    private final FuncionarioMapper funcionarioMapper;

    public FuncionarioService(FuncionarioRepository funcionarioRepository, SetorRepository setorRepository, FuncionarioMapper funcionarioMapper) {
        this.funcionarioRepository = funcionarioRepository;
        this.setorRepository = setorRepository;
        this.funcionarioMapper = funcionarioMapper;
    }

    @Transactional(readOnly = true)
    public List<FuncionarioResponse> listar(Long setorId) {
        List<Funcionario> lista = setorId == null
                ? funcionarioRepository.findByAtivoTrueOrderByNomeAsc()
                : funcionarioRepository.findBySetorAndAtivoTrueOrderByNomeAsc(buscarSetorAtivo(setorId));

        return funcionarioMapper.toResponseList(lista);
    }

    @Transactional
    public FuncionarioResponse criar(FuncionarioRequest request){
        if (funcionarioRepository.existsByEmailIgnoreCase(request.email())){
            throw new RuntimeException("Já existe um funcionario com o email informado");
        }

        Funcionario funcionario =  funcionarioMapper.toEntity(request, buscarSetorAtivo(request.setorId()));

        return funcionarioMapper.toResponse(funcionarioRepository.save(funcionario));
    }

    @Transactional
    public FuncionarioResponse atualizar(Long id, FuncionarioRequest funcionarioRequest){
        Funcionario funcionario = buscarEntidade(id);

        if (funcionarioRepository.existsByEmailIgnoreCase(funcionarioRequest.email())){
            throw new RuntimeException("");
        }
        funcionario.setNome(funcionarioRequest.nome());
        funcionario.setEmail(funcionario.getEmail());
        funcionario.setSetor(buscarSetorAtivo(funcionarioRequest.setorId()));
        return funcionarioMapper.toResponse(funcionario);
    }

    @Transactional
    public void desabilitar(Long id){
        buscarEntidade(id).setAtivo(false);
    }

    @Transactional(readOnly = true)
    public FuncionarioResponse buscar(Long id){
        return funcionarioMapper.toResponse(buscarEntidade(id));
    }

    private Funcionario buscarEntidade(Long id){
        return funcionarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
    }

    private Setor buscarSetorAtivo(Long setorId) {
        Setor setor = setorRepository.findById(setorId).orElseThrow(() -> new RuntimeException("O setor não encontrado"));
        if (!setor.isAtivo()) {
            throw  new RuntimeException("O setor " + setor.getSigla() + " esta inativo.");
        }
        return setor;
    }
}
