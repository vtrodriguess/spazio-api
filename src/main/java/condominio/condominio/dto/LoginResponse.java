package condominio.condominio.dto;

import condominio.condominio.entities.Usuario;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private String nome;
    private String email;
    private Usuario.Role tipoPerfil;
}
