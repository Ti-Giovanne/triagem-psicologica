package com.triagem.psicologica.controller;

import com.triagem.psicologica.model.Usuario;
import com.triagem.psicologica.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/cadastro")
    public String abrirCadastro(Model model) {

    model.addAttribute("usuario", new Usuario());

    return "cadastro";
}

    @PostMapping("/salvar")
    public String salvarUsuario(@Valid Usuario usuario,
        BindingResult result) {

        if (result.hasErrors()) {
        return "cadastro";
    }

    usuarioRepository.save(usuario);

    return "redirect:/";
}

    @GetMapping("/listar-usuarios")
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioRepository.findAll();
        model.addAttribute("usuarios", usuarios);
        return "usuarios";
    }
}
