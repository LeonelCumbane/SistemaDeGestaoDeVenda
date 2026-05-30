package netcusoft.gestao_vendav2.model.servico;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;
import netcusoft.gestao_vendav2.model.entidade.Permissao;
import netcusoft.gestao_vendav2.model.entidade.PermissaoUsuario;
import netcusoft.gestao_vendav2.model.repositorio.impl.PermissaoRepositorioImpl;
import netcusoft.gestao_vendav2.model.repositorio.impl.PermissaoUsuarioRepositorioImpl;

public class PermissaoServico {

    private PermissaoUsuarioRepositorioImpl permissaoUsuarioRepositorioImpl;
    private PermissaoRepositorioImpl permissaoRepositorioImpl;

    public PermissaoServico() {
        permissaoRepositorioImpl = new PermissaoRepositorioImpl();
        permissaoUsuarioRepositorioImpl = new PermissaoUsuarioRepositorioImpl();
    }

    public void validarPermissao(Long permissaoId, Long usuarioId) throws IOException {
        PermissaoUsuario permissaoUsuario=PermissaoUsuario.builder()
                .permissaoId(permissaoId)
                .usuarioId(usuarioId)
                .build();
        Optional<PermissaoUsuario>lista=buscarPermissaoUsuario(permissaoUsuario);
       if (lista.isEmpty()) {
            String mensagem = "Sem permissao para esta ação";
            JOptionPane.showMessageDialog(null, mensagem, "Permissao", JOptionPane.ERROR_MESSAGE);

            throw new RuntimeException(mensagem);

        }
    }

    
    
    public Optional<PermissaoUsuario>buscarPermissaoUsuario(PermissaoUsuario permissaoUsuario) throws IOException{
        return permissaoUsuarioRepositorioImpl.buscarPeloPermissaoIdEUsuarioId(permissaoUsuario);
    }
    
    public List<Permissao> buscarTodasPermissoes() {
        return permissaoRepositorioImpl.buscarTodos();
    }

    
    
    
    
    
    
    
    public List<PermissaoUsuario> buscarTodasPermissaoUsuario(Long usuarioId) throws IOException {
        return permissaoUsuarioRepositorioImpl.buscarPeloUsuarioId(usuarioId);

    }

    public Optional<Permissao> buscarPermissaoPeloId(Long permissaoId) {
        return permissaoRepositorioImpl.buscarPeloId(permissaoId);
    }
 
  public boolean salva(PermissaoUsuario permissaoUsuario){
      System.out.println("Permissao do usuario " + permissaoUsuario);
      return permissaoUsuarioRepositorioImpl.salvar(permissaoUsuario);
  }  
  
public Optional<Permissao> buscarPermissaoPeloNome(String nome)  throws  IOException, SQLException{
    return permissaoRepositorioImpl.buscarPeloNome(nome);
}    
    
    
      public boolean remover(PermissaoUsuario permissaoUsuario){
        return permissaoUsuarioRepositorioImpl.removerPeloId(permissaoUsuario);
    }
}
