/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package netcusoft.gestao_vendav2;

import java.time.LocalDateTime;
import netcusoft.gestao_vendav2.model.entidade.Categoria;
import netcusoft.gestao_vendav2.model.entidade.Usuario;
import netcusoft.gestao_vendav2.model.repositorio.impl.CategoriaRepositorio;
import netcusoft.gestao_vendav2.model.repositorio.impl.PermissaoUsuarioRepositorioImpl;
import netcusoft.gestao_vendav2.model.repositorio.impl.UsuarioRepositorioImpl;
import netcusoft.gestao_vendav2.view.formulario.Login;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 *
 * @author leonel
 */
public class Gestao_vendav2 {
//    public static void main(String[] args) {
//        Categoria categoria = Categoria.builder()
//                .id(1L)
//                .nome("Carnes")
//                .descricao("Carne de vaca")
//                .build();
//        System.err.println("\t\t\t\t\tTem o meu main");
//        CategoriaRepositorio repositorio = new CategoriaRepositorio();
//       // System.out.println("RESULTADO: " + repositorio.salvar(categoria));
//        System.out.println("INSERCAO: " + repositorio.salvar(categoria));
//        System.out.println("RESULTADO " + repositorio.buscarTodos());
//        System.out.println("RESULTADO: " + repositorio.removerPeloId(7L));
//        //System.out.println("buscar pelo id apenas 2 " + repositorio.buscarPeloId(2L));
//
//    }
        public static void main(String[] args) {
            
             java.awt.EventQueue.invokeLater(() -> {
        new Login().setVisible(true);
    });
//        Usuario usuario = Usuario.builder()
//                .nome("usuario")
//                .email("usuario@gmail.com")
//                .senha(new BCryptPasswordEncoder().encode("usuario"))
//                .perfil("padrao")
//                .estado(false)
//                .dataCriacao(LocalDateTime.now())
//                .ultimoLogin(LocalDateTime.now())
//                .build();
//        UsuarioRepositorioImpl rep = new UsuarioRepositorioImpl();
//        rep.salvar(usuario);
    }
}
