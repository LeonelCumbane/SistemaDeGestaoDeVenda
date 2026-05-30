
package netcusoft.gestao_vendav2.model.entidade;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VendaItem {
    private Long vendaId;
    private Long produtoId;
    private int quantidade;
    
    private BigDecimal desconto;
    private BigDecimal preco;
    private BigDecimal total;
    
    
}
