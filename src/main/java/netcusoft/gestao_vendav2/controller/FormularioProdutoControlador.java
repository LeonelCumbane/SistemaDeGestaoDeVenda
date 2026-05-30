package netcusoft.gestao_vendav2.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import netcusoft.gestao_vendav2.model.servico.ProdutoServico;
import netcusoft.gestao_vendav2.view.formulario.PanelProduto;
import netcusoft.gestao_vendav2.view.modelo.TabelaModeloProduto;

public class FormularioProdutoControlador implements ActionListener {

    private PanelProduto panelProduto;
    private ProdutoServico produtoServico;
    private TabelaModeloProduto tabelaModeloProduto;

    public FormularioProdutoControlador(PanelProduto panelProduto) {
        this.panelProduto = panelProduto;
        produtoServico = new ProdutoServico();
        atualizarTabelaProduto();
    }

    private void atualizarTabelaProduto() {
        tabelaModeloProduto = new TabelaModeloProduto(produtoServico.buscarTodos());
        panelProduto.getTabelaProduto().setModel(tabelaModeloProduto);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String acao=e.getActionCommand().toLowerCase();
        System.out.println(acao);
        switch(acao) {
            case "adicionar"->{mostrarTelaDeCadastroprodutoCategoria();}
                
        
        }
    }
    private void mostrarTelaDeCadastroprodutoCategoria(){
        panelProduto.getDashboard().setForm(panelProduto.getTela());
    }

}
