/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netcusoft.gestao_vendav2.view.componentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JComboBox;

/**
 *
 * @author leonel
 */
public class ComboBox  extends JComboBox{

    public ComboBox() {
        setBackground(new Color(0,0,0,0));
        setForeground(Color.decode("#1D1BB6"));
        setForeground(new Color(200,200,200));
        setFont(new Font("SansSerif",0,13));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2=(Graphics2D)g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(28,181,224,80));
        g2.fillRoundRect(0,0,getWidth(),getHeight(),5,5);
        super.paintComponent(g);
    }
    
    
    
}
