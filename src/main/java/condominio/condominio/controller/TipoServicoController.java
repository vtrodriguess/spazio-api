package condominio.condominio.controller;

import condominio.condominio.entities.TipoServico;
import condominio.condominio.service.ServicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
@CrossOrigin(origins = "*")
public class TipoServicoController {

    private ServicoService servicoService;

    public TipoServicoController(ServicoService servicoService) {
        this.servicoService = servicoService;
    }

    @GetMapping
    public List<TipoServico> getTipoServicos(){
       return servicoService.listarTipoServicos();
    }

    @PostMapping
    public TipoServico criarTipoServico(@RequestBody TipoServico tp){
        return servicoService.criarServico(tp);
    }
}
