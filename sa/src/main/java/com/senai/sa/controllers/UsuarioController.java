package com.senai.sa.controllers;

import com.senai.sa.dtos.LoginDto;
import com.senai.sa.dtos.UsuarioCadastroDto;
import com.senai.sa.services.UsuarioService;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UsuarioController {

    //--Injetar dependencia do service
    private final UsuarioService service;
    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public String realizarLogin(@ModelAttribute("loginDto") LoginDto loginDto, Model model){

        boolean retorno = service.fazerLogin(loginDto);

        System.out.println("email: " + loginDto.getEmail());
        System.out.println("senha: " + loginDto.getSenha());

        if (retorno){
            //--deu certo
            System.out.println("deu certo");
            return "redirect:/home";
        }

        //--deu errado
        System.out.println("deu errado");

        model.addAttribute("erro","Email ou senha inválida!!!");

        return "login";
    }

    @PostMapping("/usuarioinserir")
    public String inserirUsuario(@ModelAttribute("usuario") UsuarioCadastroDto usuarioCadastroDto){

        boolean retorno = service.inserirUsuario(usuarioCadastroDto);
        return "redirect:/usuariolista";

    }

}
