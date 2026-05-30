/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netcusoft.gestao_vendav2.model.entidade;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@lombok.AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
/**
 *
 * @author leonel
 */
public class Estoque {
     private Long id;
    private Long produtoId;
    private Integer quantidade;
    private Boolean estado;
    private Long UsuarioId;
    
    private LocalDateTime dataCriacao;
    
    
    
}
