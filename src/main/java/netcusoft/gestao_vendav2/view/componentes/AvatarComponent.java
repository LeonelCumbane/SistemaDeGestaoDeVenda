/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netcusoft.gestao_vendav2.view.componentes;

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JComponent;

/**
 *
 * @author leonel
 */
public class AvatarComponent extends JComponent{
     private Avatar avatar;

    public AvatarComponent(Avatar avatar) {
        this.avatar = avatar;
        setDoubleBuffered(true);

        setPreferredSize(new Dimension(100, 100));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        avatar.paint(g);
    }

    public void setAvatar(Avatar avatar) {
        this.avatar = avatar;
    }

    public Avatar getAvatar() {
        return avatar;
    }
    
}
