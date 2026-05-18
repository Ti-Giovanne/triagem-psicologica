package com.triagem.psicologica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.triagem.psicologica.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
        Usuario findByEmailAndSenha(String email, String senha);
}
