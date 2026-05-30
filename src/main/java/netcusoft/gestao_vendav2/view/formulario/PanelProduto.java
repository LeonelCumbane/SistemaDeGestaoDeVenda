package netcusoft.gestao_vendav2.view.formulario;

import java.awt.Color;
import netcusoft.gestao_vendav2.view.componentes.MenuPanel;
import javax.accessibility.AccessibleContext;
import javax.swing.JLabel;

import javax.swing.JPanel;
import javax.swing.JTable;

import javax.swing.JButton;
import javax.swing.event.EventListenerList;
import javax.swing.plaf.ComponentUI;
import netcusoft.gestao_vendav2.controller.FormularioUsuarioControler;
import netcusoft.gestao_vendav2.controller.FormularioProdutoControlador;
import netcusoft.gestao_vendav2.view.componentes.Tabela;

import netcusoft.gestao_vendav2.view.formulario.produto.Tela;

public class PanelProduto extends javax.swing.JPanel {

    private int x, y;
    public Color cor1, cor2;
    private FormularioProdutoControlador formularioProdutoControlador;
    private MenuPanel menuPanel;
    private Dashboard dashboard;
    private Tela tela;

    public PanelProduto(Long usuarioId, Dashboard dashboard) {

        initComponents();

        setOpaque(false);
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        this.dashboard = dashboard;
        tela = new Tela();

        formularioProdutoControlador = new FormularioProdutoControlador(this);
        eventoDosBotoes();
        eventoDoMouse();

    }

    public Tela getTela() {
        return tela;
    }

    public Dashboard getDashboard() {
        return dashboard;
    }

    private void eventoDosBotoes() {
        botaoAdicionar.addActionListener(formularioProdutoControlador);
        botaoAtualizar.addActionListener(formularioProdutoControlador);

        botaoImprimir.addActionListener(formularioProdutoControlador);
        botaoRemover.addActionListener(formularioProdutoControlador);
//       
    }

    private void eventoDoMouse() {
        //tabelaUsuarios.addMouseListener((MouseListener) formularioProdutoControlador);

    }

    public JTable getTabelaProduto() {
        return tabelaProduto;
    }

    public JButton getBotaoAdicionar() {
        return botaoAdicionar;
    }

    public JButton getBotaoAtualizar() {
        return botaoAtualizar;

    }

    public JButton getBotaoRemover() {
        return botaoRemover;

    }

    public JButton getBotaoImprimir() {
        return botaoImprimir;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        botaoAdicionar = new javax.swing.JButton();
        botaoAtualizar = new javax.swing.JButton();
        botaoRemover = new javax.swing.JButton();
        botaoImprimir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaProduto = new netcusoft.gestao_vendav2.view.componentes.Tabela();

        setPreferredSize(new java.awt.Dimension(627, 500));

        jLabel1.setBackground(new java.awt.Color(102, 102, 102));
        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 51));
        jLabel1.setText("Produtos");

        jPanel1.setLayout(new java.awt.GridLayout(1, 0, 10, 0));

        botaoAdicionar.setBackground(new java.awt.Color(0, 0, 102));
        botaoAdicionar.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        botaoAdicionar.setForeground(new java.awt.Color(255, 255, 255));
        botaoAdicionar.setText("Adicionar");
        botaoAdicionar.setName("adicionar"); // NOI18N
        botaoAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoAdicionarActionPerformed(evt);
            }
        });
        jPanel1.add(botaoAdicionar);

        botaoAtualizar.setBackground(new java.awt.Color(0, 0, 102));
        botaoAtualizar.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        botaoAtualizar.setForeground(new java.awt.Color(255, 255, 255));
        botaoAtualizar.setText("Atualizar");
        botaoAtualizar.setName("atualizar"); // NOI18N
        jPanel1.add(botaoAtualizar);

        botaoRemover.setBackground(new java.awt.Color(0, 0, 102));
        botaoRemover.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        botaoRemover.setForeground(new java.awt.Color(255, 255, 255));
        botaoRemover.setText("Remover");
        botaoRemover.setName("remover"); // NOI18N
        jPanel1.add(botaoRemover);

        botaoImprimir.setBackground(new java.awt.Color(0, 0, 102));
        botaoImprimir.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        botaoImprimir.setForeground(new java.awt.Color(255, 255, 255));
        botaoImprimir.setText("Imprimir");
        botaoImprimir.setActionCommand("imprimir");
        botaoImprimir.setName("imprimir"); // NOI18N
        botaoImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botaoImprimirActionPerformed(evt);
            }
        });
        jPanel1.add(botaoImprimir);

        tabelaProduto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tabelaProduto);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 615, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents
    private void botaoAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoAdicionarActionPerformed


    }//GEN-LAST:event_botaoAdicionarActionPerformed

    public Color getCor1() {
        return cor1;
    }

    public void setCor1(Color cor1) {
        this.cor1 = cor1;
    }

    public Color getCor2() {
        return cor2;
    }

    public void setCor2(Color cor2) {
        this.cor2 = cor2;
    }

    public JButton getjButton1() {
        return botaoAdicionar;
    }

    public void setjButton1(JButton jButton1) {
        this.botaoAdicionar = jButton1;
    }

    public JButton getjButton2() {
        return botaoAtualizar;
    }

    public void setjButton2(JButton jButton2) {
        this.botaoAtualizar = jButton2;
    }

    public JButton getjButton3() {
        return botaoRemover;
    }

    public void setjButton3(JButton jButton3) {
        this.botaoRemover = jButton3;
    }

    public JButton getjButton5() {
        return botaoImprimir;
    }

    public void setjButton5(JButton jButton5) {
        this.botaoImprimir = jButton5;
    }

    public JLabel getjLabel1() {
        return jLabel1;
    }

    public void setjLabel1(JLabel jLabel1) {
        this.jLabel1 = jLabel1;
    }

    public JPanel getjPanel1() {
        return jPanel1;
    }

    public void setjPanel1(JPanel jPanel1) {
        this.jPanel1 = jPanel1;
    }

    public ComponentUI getUi() {
        return ui;
    }

    public void setUi(ComponentUI ui) {
        this.ui = ui;
    }

    public EventListenerList getListenerList() {
        return listenerList;
    }

    public void setListenerList(EventListenerList listenerList) {
        this.listenerList = listenerList;
    }

    public AccessibleContext getAccessibleContext() {
        return accessibleContext;
    }

    public void setAccessibleContext(AccessibleContext accessibleContext) {
        this.accessibleContext = accessibleContext;
    }

    private void botaoImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoImprimirActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_botaoImprimirActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoAdicionar;
    private javax.swing.JButton botaoAtualizar;
    private javax.swing.JButton botaoImprimir;
    private javax.swing.JButton botaoRemover;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private netcusoft.gestao_vendav2.view.componentes.Tabela tabelaProduto;
    // End of variables declaration//GEN-END:variables
}
