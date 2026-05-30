package netcusoft.gestao_vendav2.model.entidade;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author leonel
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstoqueHistorico {

    private Long id;
    private String produto;
    private Integer quantidade;
    private String estado;
    private String observacao;
    private String usuarioId;
    private LocalDateTime dataCriacao;

    private LocalDateTime usuariocricao;

}
