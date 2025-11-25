package condominio.condominio.dto;

public class CadastroServicoDTO {

    private Long id_prestador;
    private Long id_tipo_servico;
    private Double preco;

    public CadastroServicoDTO(Long id_prestador, Long id_tipo_servico, Double preco) {
        this.id_prestador = id_prestador;
        this.id_tipo_servico = id_tipo_servico;
        this.preco = preco;
    }

    public Long getId_prestador() {
        return id_prestador;
    }

    public Long getId_tipo_servico() {
        return id_tipo_servico;
    }

    public Double getPreco() {
        return preco;
    }

    public void setId_prestador(Long id_prestador) {
        this.id_prestador = id_prestador;
    }

    public void setId_tipo_servico(Long id_tipo_servico) {
        this.id_tipo_servico = id_tipo_servico;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
