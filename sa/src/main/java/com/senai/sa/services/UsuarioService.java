package com.senai.sa.services;

import com.senai.sa.dtos.LoginDto;
import com.senai.sa.dtos.UsuarioAtualizarDto;
import com.senai.sa.dtos.UsuarioCadastroDto;
import com.senai.sa.dtos.UsuarioDto;
import com.senai.sa.entities.UsuarioEntity;
import com.senai.sa.repositories.UsuarioRespository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    //--Injeção de dependencia do repositório
    private final UsuarioRespository repository;
    public UsuarioService(UsuarioRespository repository) {
        this.repository = repository;
    }

    public boolean fazerLogin(LoginDto loginDto){

        Optional<UsuarioEntity> usuarioOP =
                repository.findByEmailAndSenha(loginDto.getEmail(), loginDto.getSenha());

        if (usuarioOP.isPresent()){
            return true;
        }
        return false;
    }

    public List<UsuarioDto> obterUsuarios(){

        List<UsuarioEntity> lista = repository.findAll();

        List<UsuarioDto> listaDto = new ArrayList<>();

        for (UsuarioEntity usuario : lista){

            UsuarioDto usuarioDto = new UsuarioDto();
            usuarioDto.setId(usuario.getId());
            usuarioDto.setNome(usuario.getNome());
            usuarioDto.setEmail(usuario.getEmail());

            listaDto.add(usuarioDto);
        }

        return listaDto;
    }

    public Boolean inserirUsuario(UsuarioCadastroDto usuarioCadastroDto){

        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setNome(usuarioCadastroDto.getNome());
        usuario.setEmail(usuarioCadastroDto.getEmail());
        usuario.setSenha(usuarioCadastroDto.getSenha());
        repository.save(usuario);
        return true;

    }

    public UsuarioAtualizarDto obterUsuarioPorId(Long id){

        UsuarioAtualizarDto usuarioDto = new UsuarioAtualizarDto();

        Optional<UsuarioEntity> usuarioOP = repository.findById(id);

        if (usuarioOP.isPresent()){
            usuarioDto.setId(usuarioOP.get().getId());
            usuarioDto.setNome(usuarioOP.get().getNome());
            usuarioDto.setEmail(usuarioOP.get().getEmail());
            usuarioDto.setSenha(usuarioOP.get().getSenha());
        } else {
            usuarioDto.setId(0L);
        }

        return usuarioDto;

    }

}
