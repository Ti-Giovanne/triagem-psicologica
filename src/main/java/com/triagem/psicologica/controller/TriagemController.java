package com.triagem.psicologica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TriagemController {

    @GetMapping("/triagem")
    public String abrirTriagem() {
        return "triagem";
    }

    @PostMapping("/resultado")
    public String calcularResultado(
            @RequestParam int pergunta1,
            @RequestParam int pergunta2,
            @RequestParam int pergunta3,
            Model model) {

        int total = pergunta1 + pergunta2 + pergunta3;

        String resultado;

        if (total <= 3) {
            resultado = "Baixo nível de atenção";
        } else if (total <= 6) {
            resultado = "Médio nível de atenção";
        } else {
            resultado = "Alto nível de atenção";
        }

        model.addAttribute("resultado", resultado);
        model.addAttribute("pontuacao", total);

        return "resultado";
    }
}