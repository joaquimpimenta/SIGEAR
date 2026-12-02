package com.api.atas_reuniao.service;

import com.api.atas_reuniao.repository.FuncionarioRepository;
import com.api.atas_reuniao.repository.SetorRepository;
import org.springframework.stereotype.Service;

@Service
public class SetorService {

    private final SetorRepository setorRepository;
    private final FuncionarioRepository funcionarioRepository;

    public SetorService(SetorRepository setorRepository, FuncionarioRepository funcionarioRepository) {
        this.setorRepository = setorRepository;
        this.funcionarioRepository = funcionarioRepository;
    }





}
