package netcusoft.gestao_vendav2.model.repositorio.impl;

import netcusoft.gestao_vendav2.model.entidade.Produto;

public class ProdutoRepositorioImpl extends CrudRepositorioImpl<Produto>{
    
    public ProdutoRepositorioImpl() {
        super(Produto.class);
    }
    
}
