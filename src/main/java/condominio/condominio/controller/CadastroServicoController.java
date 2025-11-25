package condominio.condominio.controller;

import condominio.condominio.dto.CadastroServicoDTO;
import condominio.condominio.entities.CadastroServico;
import condominio.condominio.repositories.CadastroServicoRepository;
import condominio.condominio.service.CadastrarServicoPrestador;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cadastrarServico")
@CrossOrigin(origins = "*")
public class CadastroServicoController {

    private CadastrarServicoPrestador cadastrarServicoPrestador;

    public CadastroServicoController(CadastrarServicoPrestador cadastrarServicoPrestador) {
        this.cadastrarServicoPrestador = cadastrarServicoPrestador;
    }

    @PostMapping
    public CadastroServico cadastrarServico(@RequestBody CadastroServicoDTO dto) {
       return cadastrarServicoPrestador.cadastrarServicoPrestador(dto);
    }
}
