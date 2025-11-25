package condominio.condominio.controller;

import condominio.condominio.dto.LoginRequest;
import condominio.condominio.dto.LoginResponse;
import condominio.condominio.entities.Usuario;
import condominio.condominio.repositories.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import static condominio.condominio.dto.LoginResponse.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UsuarioRepository usuarioRepository;

    public AuthController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmailAndSenha(
                request.getEmail(),
                request.getSenha()
        ).orElseThrow(() -> new RuntimeException("ERRO: Usuário ou senha inválidos"));

        return LoginResponse.builder()
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .tipoPerfil(usuario.getRole())
                .build();
    }
}
