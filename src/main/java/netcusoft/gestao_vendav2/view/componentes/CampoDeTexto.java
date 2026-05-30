/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netcusoft.gestao_vendav2.view.componentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JTextField;

/**
 *
 * @author leonel
 */
public class CampoDeTexto extends JTextField {
    private String dicas;
    private Icon prefixoIcon;
    private Icon sufixoIcon;
    private Color cor;

    public CampoDeTexto() {
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(0, 0, 0, 0));
        setForeground(Color.decode("#1D1B86"));
        setFont(new Font("sansserif", 0, 14));
        setSelectionColor(new Color(75, 175, 152));
        this.cor = new Color(28, 181, 224, 80);
        setOpaque(true);
    }
    
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(cor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 5, 5);
        paintIcon(g);
        super.paintComponent(g);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        if (getText().length() == 0) {
            int h = getHeight();
            ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            Insets ins = getInsets();
            FontMetrics fm = g.getFontMetrics();
            g.setColor(new Color(200, 200, 200));
            g.drawString(dicas, ins.left, h / 2 + fm.getAscent() / 2 - 2);
        }
    }

    private void paintIcon(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        if (prefixoIcon != null) {
            Image prefix = ((ImageIcon) prefixoIcon).getImage();
            int altura = (getHeight() - prefixoIcon.getIconHeight()) / 2;
            g2.drawImage(prefix, 10, altura, this);
        }
        if (sufixoIcon != null) {
            Image suffix = ((ImageIcon) sufixoIcon).getImage();
            int y = (getHeight() - sufixoIcon.getIconHeight()) / 2;
            g2.drawImage(suffix, getWidth() - sufixoIcon.getIconWidth() - 10, y, this);
        }
    }

    private void initBorder() {
        int esquerda = 15;
        int direito = 15;
        //  5 is default
        if (prefixoIcon != null) {
            esquerda = prefixoIcon.getIconWidth() + 15;
        }
        if (sufixoIcon != null) {
            direito = sufixoIcon.getIconWidth() + 15;
        }
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, esquerda, 10, direito));
    }
    
    public void setPrefixoIcon(Icon prefixoIcon) {
        this.prefixoIcon = prefixoIcon;
        initBorder();
    }
    
    public void setSufixoIcon(Icon sufixoIcon) {
        this.sufixoIcon = sufixoIcon;
        initBorder();
    }
    
    public void setDicas(String dica) {
        this.dicas = dica;
    }

    public void setCor(Color color) {
        this.cor = color;
    }
        // /funcional quitu... mas com flicker
//     public CampoDeTexto() {
//        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//        setBackground(new Color(0, 0, 0, 0));
//        setForeground(Color.decode("#1D1BB6"));
//        setFont(new Font("sanserif", 0, 13));
//        setSelectionColor(new Color(71, 175, 152));
//        this.cor = new Color(28, 181, 223, 80);
//
//    }
//
//    @Override
//    protected void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        Graphics2D graphics2D = (Graphics2D) g;
//
//        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//        graphics2D.setColor(cor);
//        graphics2D.fillRoundRect(0, 0, getWidth(), getHeight(), 5, 5);
//        paintIcon(g);
//        // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
//    }
//
//    @Override
//    public void paint(Graphics g) {
//        super.paint(g); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
//
//        if (getText().length() == 0) {
//            int altura = getHeight();
//            ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
//            Insets ins = getInsets();
//            FontMetrics fm = g.getFontMetrics();
//            g.setColor(new Color(200, 200, 200));
//            g.drawString(dicas, ins.left, altura / 2 + fm.getAscent() / 2 - 2);
//
//        }
//    }
//
//    private void paintIcon(Graphics g) {
//        Graphics2D graphics2D = (Graphics2D) g;
//
//        if (prefixoIcon != null) {
//            Image prefixo = ((ImageIcon) prefixoIcon).getImage();
//            int altura = (getHeight() - prefixoIcon.getIconHeight()) / 2;
//            graphics2D.drawImage(prefixo, 10, altura, this);
//        }
//
//    }
//
//    private void inicializarBoard() {
//        int esquerda = 10;
//
//        if (prefixoIcon != null) {
//            esquerda = prefixoIcon.getIconWidth() + 15;
//
//        }
//        setBorder(BorderFactory.createEmptyBorder(10, esquerda, 10, 10));
//    }
//
//    public String getDicas() {
//        return dicas;
//    }
//
//    public void setDicas(String dicas) {
//        this.dicas = dicas;
//    }
//
//    public Icon getPrefixoIcon() {
//        return prefixoIcon;
//    }
//
//    public void setPrefixoIcon(Icon prefixoIcon) {
//        this.prefixoIcon = prefixoIcon;
//        inicializarBoard();
//    }
//
//    public Color getCor() {
//        return cor;
//    }
//
//    public void setCor(Color cor) {
//        this.cor = cor;
//    }
}

    

