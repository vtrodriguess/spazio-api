package condominio.condominio.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "servico")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CadastroServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_servico")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_prestador")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_tipo_servico")
    private TipoServico tipoServico;

    private Double preco;

    public CadastroServico(Usuario usuario, TipoServico tipoServico, Double preco) {
        this.usuario = usuario;
        this.tipoServico = tipoServico;
        this.preco = preco;
    }
}
