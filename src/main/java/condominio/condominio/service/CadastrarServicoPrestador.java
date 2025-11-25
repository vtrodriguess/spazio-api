package condominio.condominio.service;

import condominio.condominio.dto.CadastroServicoDTO;
import condominio.condominio.entities.CadastroServico;
import condominio.condominio.entities.TipoServico;
import condominio.condominio.entities.Usuario;
import condominio.condominio.repositories.CadastroServicoRepository;
import condominio.condominio.repositories.TipoServicoRepository;
import condominio.condominio.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class CadastrarServicoPrestador {

    private final CadastroServicoRepository cadastroServicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TipoServicoRepository tipoServicoRepository;

    public CadastrarServicoPrestador(CadastroServicoRepository cadastroServicoRepository, UsuarioRepository usuarioRepository, TipoServicoRepository tipoServicoRepository) {
        this.cadastroServicoRepository = cadastroServicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.tipoServicoRepository = tipoServicoRepository;
    }

    public CadastroServico cadastrarServicoPrestador(CadastroServicoDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getId_prestador())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        TipoServico tipoServico = tipoServicoRepository.findById(dto.getId_tipo_servico())
                .orElseThrow(() -> new RuntimeException("Tipo de serviço não encontrado"));

        CadastroServico cs = new CadastroServico(usuario, tipoServico, dto.getPreco());
        return cadastroServicoRepository.save(cs);
    }
}
