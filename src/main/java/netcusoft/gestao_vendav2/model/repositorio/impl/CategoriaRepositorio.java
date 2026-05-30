package netcusoft.gestao_vendav2.model.repositorio.impl;

import netcusoft.gestao_vendav2.model.entidade.Categoria;
import java.util.List;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import netcusoft.gestao_vendav2.model.entidade.Categoria;

/**
 *
 * @author leonel
 */
//@Builder
//@Data
//@Deprecated
//@NoArgsConstructor
public class CategoriaRepositorio extends CrudRepositorioImpl {

    public CategoriaRepositorio() {
        super(Categoria.class);
    }

//    public static void main(String[] args) {
//        Categoria categoria = Categoria.builder()
//                .id(3L)
//                .nome("Livro")
//                .descricao("Romance")
//                .build();
//        System.out.println("Tem o meu main");
//        CategoriaRepositorio repositorio = new CategoriaRepositorio();
//        System.out.println("RESULTADO: " + repositorio.salvar(categoria));
//        System.out.println("RESULTADO " + repositorio.buscarTodos());
//        System.out.println("RESULTADO: " + repositorio.removerPeloId(4L));
//
//    }
}
