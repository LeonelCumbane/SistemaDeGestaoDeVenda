package netcusoft.gestao_vendav2.view.componentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.accessibility.AccessibleContext;
import javax.swing.JLabel;
import javax.swing.event.EventListenerList;
import javax.swing.plaf.ComponentUI;
import netcusoft.gestao_vendav2.view.modelo.ModelMenu;

public class Item extends javax.swing.JPanel {

    private boolean selecionado;
    private boolean over;

    public Item(ModelMenu modelMenu) {
        initComponents();
        setOpaque(false);

        switch (modelMenu.getTipoMenu()) {
            case MENU -> {
                lblIconMenu.setIcon(modelMenu.toIcon());
                lblNomeMenu.setText(modelMenu.getNome());

            }

            case TITULO -> {
                lblIconMenu.setText(modelMenu.getNome());
                lblIconMenu.setFont(new Font("SansSerif", 1, 12));
                lblIconMenu.setForeground(Color.BLACK);
                lblNomeMenu.setVisible(false);

            }
            case VAZIO -> {
                lblNomeMenu.setText("");
            }

        }
    }

    public void setSelecionado(boolean selecionado) {
        this.selecionado = selecionado;
        repaint();
    }

    public void setOver(boolean over) {
        this.over = over;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (selecionado || over) {
             Graphics2D graphics2D = (Graphics2D) g;
            graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (selecionado) {
                graphics2D.setColor(new Color(255, 255,255, 80));
            } else {
                graphics2D.setColor(new Color(255, 255, 255,80));
            }
            graphics2D.fillRoundRect(10, 0, getWidth() - 20, getHeight(), 5, 5);
       }
    }

    public JLabel getLblIconMenu() {
        return lblIconMenu;
    }

    public void setLblIconMenu(JLabel lblIconMenu) {
        this.lblIconMenu = lblIconMenu;
    }

    public JLabel getLblNomeMenu() {
        return lblNomeMenu;
    }

    public void setLblNomeMenu(JLabel lblNomeMenu) {
        this.lblNomeMenu = lblNomeMenu;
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblIconMenu = new javax.swing.JLabel();
        lblNomeMenu = new javax.swing.JLabel();

        lblNomeMenu.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        lblNomeMenu.setForeground(new java.awt.Color(255, 255, 255));
        lblNomeMenu.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblNomeMenu.setText("Item");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblIconMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNomeMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNomeMenu, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
            .addComponent(lblIconMenu, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblIconMenu;
    private javax.swing.JLabel lblNomeMenu;
    // End of variables declaration//GEN-END:variables
}
