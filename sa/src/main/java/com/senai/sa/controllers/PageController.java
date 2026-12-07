package com.senai.sa.controllers;

import com.senai.sa.dtos.LoginDto;
import com.senai.sa.dtos.UsuarioAtualizarDto;
import com.senai.sa.dtos.UsuarioCadastroDto;
import com.senai.sa.dtos.UsuarioDto;
import com.senai.sa.services.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Controller
public class PageController {

    private final UsuarioService serviceUsuario;

    public PageController(UsuarioService serviceUsuario) {
        this.serviceUsuario = serviceUsuario;
    }

    @GetMapping
    public String inicio(){
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login(Model model){

        LoginDto loginDto = new LoginDto();
        model.addAttribute("loginDto",loginDto);

        return "login";
    }

    @GetMapping("/home")
    public String home(){
        return "home";
    }

    @GetMapping("/usuariolista")
    public String usuarioLista(Model model){

        List<UsuarioDto> usuarioLista = serviceUsuario.obterUsuarios();
        model.addAttribute("usuarios", usuarioLista);

        return "usuariolista";
    }


    @GetMapping("/usuarioinserir")
    public String usuarioInserir(Model model){

        model.addAttribute("usuario", new UsuarioCadastroDto());

        return "usuarioinserir";

    }

    @GetMapping("/usuarioatualizar/{id}")
    public String usuarioAtualizar(@PathVariable Long id, Model model){

        UsuarioAtualizarDto usuarioAtualizarDto = serviceUsuario.obterUsuarioPorId(id);

        if (usuarioAtualizarDto.getId() == 0){
            return "redirect/usuariolista";
        }

        model.addAttribute("usuario",usuarioAtualizarDto);

        return "usuarioatualizar";
    }


}
