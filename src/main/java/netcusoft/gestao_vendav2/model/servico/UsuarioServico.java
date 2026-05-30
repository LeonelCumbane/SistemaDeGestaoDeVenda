package netcusoft.gestao_vendav2.model.servico;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import netcusoft.gestao_vendav2.model.entidade.Usuario;
import netcusoft.gestao_vendav2.model.repositorio.impl.UsuarioRepositorioImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 *
 * @author leonel
 */
public class UsuarioServico {
//    public List<Usuario>buscarTodos(){
//        return usuarioRepositorio.buscartodos();
//    }

    private UsuarioRepositorioImpl usuarioRepositorio;

    public UsuarioServico() {
        usuarioRepositorio = new UsuarioRepositorioImpl();
    }

    public String login(String email, String senha) {

        Optional usuarioOptional = buscarPeloEmail(email);
        if (usuarioOptional.isPresent()) {
            Usuario usuario = (Usuario) usuarioOptional.get();

            if (validarSenha(senha, usuario.getSenha())) {
                if (!usuario.getEstado()) {
                    return "Este usuario está bloqueado(Inativo)!";
                }

                return "Login feito com sucesso!";
            }
            return " Email  ou Senha incorreta!";
        }
        return "Usuário inexistente,verifique o email!";
    }

    public boolean validarSenha(String senhaInserida, String senhaUsuario) {
        return new BCryptPasswordEncoder().matches(senhaInserida, senhaUsuario);

    }

    public List<Usuario> buscarTodos() {
        return usuarioRepositorio.buscarTodos();
    }

    public Optional< Usuario> buscarPeloId(Long id) {
        return usuarioRepositorio.buscarPeloId(id);

    }

    public Optional<Object> buscarPeloEmail(String email) {
        return usuarioRepositorio.buscarPeloEmail(email);
    }

    public boolean salvar(Usuario usuario) {
        usuario.setSenha(new BCryptPasswordEncoder().encode(usuario.getSenha()));
        return usuarioRepositorio.salvar(usuario);
    }

    public boolean remover(Long id) {
        return usuarioRepositorio.removerPeloId(id);
    }

    public void gerarRelatorioUsuarios(Long usuarioLogadoId) {
        UsuarioServico usuarioServico = new UsuarioServico();
        List<Usuario> todosUsuarios = usuarioServico.buscarTodos();

        Usuario usuarioLogadoObj = usuarioServico.buscarPeloId(usuarioLogadoId)
                .orElseThrow(() -> new RuntimeException("Usuário logado não encontrado"));

        PDFRelatorio pdfRelatorio = new PDFRelatorio();
        pdfRelatorio.gerarPDFUsuarios(todosUsuarios, usuarioLogadoObj.getNome(), usuarioLogadoObj.getEmail());
    }

}
