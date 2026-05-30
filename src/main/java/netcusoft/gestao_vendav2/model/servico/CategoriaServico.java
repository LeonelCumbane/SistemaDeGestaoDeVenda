package netcusoft.gestao_vendav2.model.servico;

import java.util.Optional;
import netcusoft.gestao_vendav2.model.entidade.Categoria;
import netcusoft.gestao_vendav2.model.repositorio.impl.CategoriaRepositorio;

public class CategoriaServico {
    private CategoriaRepositorio categoriaRepositorio;

    public CategoriaServico() {
    categoriaRepositorio= new CategoriaRepositorio();
    
    }
    public Optional<Categoria>buscarPeloId(Long id){
        return categoriaRepositorio.buscarPeloId(id);
    }
}
