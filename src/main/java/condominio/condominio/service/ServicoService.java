package condominio.condominio.service;

import condominio.condominio.entities.TipoServico;
import condominio.condominio.repositories.TipoServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

    private TipoServicoRepository tipoServicoRepository;

    public ServicoService(TipoServicoRepository tipoServicoRepository) {
        this.tipoServicoRepository = tipoServicoRepository;
    }

    public List<TipoServico> listarTipoServicos() {
        return tipoServicoRepository.findAll();
    }

    public TipoServico criarServico(TipoServico tp){
        return tipoServicoRepository.save(tp);
    }

}
