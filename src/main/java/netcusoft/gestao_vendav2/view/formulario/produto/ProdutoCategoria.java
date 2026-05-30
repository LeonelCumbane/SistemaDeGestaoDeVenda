/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package netcusoft.gestao_vendav2.view.formulario.produto;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import net.miginfocom.swing.MigLayout;
import netcusoft.gestao_vendav2.view.componentes.Botao;
import netcusoft.gestao_vendav2.view.componentes.BotaoContorno;
import netcusoft.gestao_vendav2.view.componentes.CampoDeTexto;
import netcusoft.gestao_vendav2.view.componentes.ComboBox;

/**
 *
 * @author leonel
 */
public class ProdutoCategoria extends javax.swing.JPanel {

    private Boolean estaEmCategoria;
    private CampoDeTexto textoNomeCategoria;
    private CampoDeTexto textoDescricaoCategoria;
    private JButton botaoResetCategoria;
    private Botao botaoCategoria;
    private Botao botaoProduto;
    private CampoDeTexto textoNomeProduto;
    private CampoDeTexto textoDescricaoProduto;
    private CampoDeTexto textoPrecoProduto;
    private ComboBox comboBoxCategoriaProduto;

    public ProdutoCategoria() {
        initComponents();
        produto.setVisible(true);
        categoria.setVisible(false);
        formularioProduto();
        formularioCategoria();
    }

    private void formularioProduto() {
        produto.setLayout(new MigLayout("wrap", "push[center]push", "push[]25[]10[]10[]10[]25[]push"));
        JLabel label = new JLabel("Cadastro de Produto!");
        label.setForeground(new Color(18, 81, 145));
        // label.setForeground(Color.decode("#1cb5e0"));
        label.setFont(new Font("SansSerif", 5, 20));
        produto.add(label);

        textoNomeProduto = new CampoDeTexto();
        textoNomeProduto.setDicas("Nome");

        textoNomeProduto.setOpaque(false);
        textoNomeProduto.setBackground(Color.WHITE);
        textoNomeProduto.setForeground(new Color(18, 81, 145));
        textoNomeProduto.setCaretColor(Color.BLACK);
        textoNomeProduto.setPrefixoIcon(new ImageIcon(getClass().getResource("/icons/produto.png")));
        produto.add(textoNomeProduto, "w 60%");

        textoDescricaoProduto = new CampoDeTexto();
        textoDescricaoProduto.setDicas("Descrição");

        textoDescricaoProduto.setForeground(new Color(18, 81, 145));
        textoDescricaoProduto.setOpaque(false);
        textoDescricaoProduto.setCaretColor(Color.BLACK);
        textoDescricaoProduto.setPrefixoIcon(new ImageIcon(getClass().getResource("/icons/descricao.png")));
        produto.add(textoDescricaoProduto, "w 60%");

        textoPrecoProduto = new CampoDeTexto();
        textoPrecoProduto.setDicas("Preço");
        textoPrecoProduto.setOpaque(false);
        textoPrecoProduto.setBackground(Color.WHITE);
        textoPrecoProduto.setForeground(new Color(18, 81, 145));
        textoPrecoProduto.setCaretColor(Color.BLACK);

        textoPrecoProduto.setPrefixoIcon(new ImageIcon(getClass().getResource("/icons/preco.png")));
        produto.add(textoPrecoProduto, "w 60%");

        comboBoxCategoriaProduto = new ComboBox();
        //comboBoxCategoriaProduto.setDoubleBuffered(true);
        comboBoxCategoriaProduto.setBackground(Color.WHITE);
        comboBoxCategoriaProduto.setForeground(Color.BLACK);
        comboBoxCategoriaProduto.setOpaque(true);
        comboBoxCategoriaProduto.addItem("Selecione a categoria");
        produto.add(comboBoxCategoriaProduto, "w 60%, h 35");

        botaoProduto = new Botao();
        botaoProduto.setBackground(new Color(18, 81, 145));
        botaoProduto.setForeground(Color.WHITE);
        botaoProduto.setFont(new Font("SansSerif", 1, 14));
        botaoProduto.setActionCommand("salvarproduto");
        botaoProduto.setText("Cadastrar Produto");
        produto.add(botaoProduto, "w 20%, h 40");

    }

    private void formularioCategoria() {
        categoria.setLayout(new MigLayout("wrap", "push[center]push", "push[]25[]10[]10[]10[]25[]push"));
        JLabel label = new JLabel("Cadastro de Categorias!");
        label.setForeground(Color.decode("#1cb5e0"));
        label.setFont(new Font("SansSerif", 5, 20));
        categoria.add(label);

        textoNomeCategoria = new CampoDeTexto();
        textoNomeCategoria.setDicas("Nome");
        textoNomeCategoria.setOpaque(false);
        textoNomeCategoria.setForeground(new Color(18, 81, 145));
        textoNomeCategoria.setCaretColor(Color.BLACK);
        textoNomeCategoria.setPrefixoIcon(new ImageIcon(getClass().getResource("/icons/produto.png")));
        categoria.add(textoNomeCategoria, "w 60%");

        textoDescricaoCategoria = new CampoDeTexto();
        textoDescricaoCategoria.setDicas("Descrição");
       textoDescricaoCategoria.setOpaque(false);
        textoDescricaoCategoria.setForeground(new Color(18, 81, 145));
       textoDescricaoCategoria.setCaretColor(Color.BLACK);
        textoDescricaoCategoria.setPrefixoIcon(new ImageIcon(getClass().getResource("/icons/descricao.png")));
        categoria.add(textoDescricaoCategoria, "w 60%");

        botaoResetCategoria = new JButton("Limpar");
        botaoResetCategoria.setContentAreaFilled(false);
        botaoResetCategoria.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botaoResetCategoria.setForeground(Color.decode("#1cb5e0"));
        categoria.add(botaoResetCategoria);

        botaoCategoria = new Botao();
        botaoCategoria.setBackground(new Color(18, 181, 224));
        botaoCategoria.setForeground(Color.WHITE);
        botaoCategoria.setFont(new Font("SansSerif", 1, 14));
        botaoCategoria.setActionCommand("salvarproduto");
        botaoCategoria.setText("Salvar Categoria");
        categoria.add(botaoCategoria, "w 40%, h 40");

    }

    public void mostrarProduto(Boolean mostrar) {
        if (mostrar) {
            produto.setVisible(true);
            categoria.setVisible(false);
        } else {
            produto.setVisible(false);
            categoria.setVisible(true);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JLayeredPane();
        produto = new javax.swing.JPanel();
        categoria = new javax.swing.JPanel();

        background.setLayout(new java.awt.CardLayout());

        produto.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout produtoLayout = new javax.swing.GroupLayout(produto);
        produto.setLayout(produtoLayout);
        produtoLayout.setHorizontalGroup(
            produtoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        produtoLayout.setVerticalGroup(
            produtoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        background.add(produto, "card3");

        categoria.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout categoriaLayout = new javax.swing.GroupLayout(categoria);
        categoria.setLayout(categoriaLayout);
        categoriaLayout.setHorizontalGroup(
            categoriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        categoriaLayout.setVerticalGroup(
            categoriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        background.add(categoria, "card2");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.Alignment.TRAILING)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane background;
    private javax.swing.JPanel categoria;
    private javax.swing.JPanel produto;
    // End of variables declaration//GEN-END:variables
}
