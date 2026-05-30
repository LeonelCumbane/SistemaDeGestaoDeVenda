//package netcusoft.gestao_vendav2.view.componentes;
//import java.awt.AlphaComposite;
//import java.awt.Color;
//import java.awt.Cursor;
//import java.awt.Graphics;
//import java.awt.Graphics2D;
//import java.awt.Point;
//import java.awt.RenderingHints;
//import java.awt.event.MouseAdapter;
//import java.awt.event.MouseEvent;
//import java.awt.image.BufferedImage;
//import javax.swing.JButton;
//import javax.swing.border.EmptyBorder;
//import org.jdesktop.animation.timing.Animator;
//import org.jdesktop.animation.timing.TimingTarget;
//import org.jdesktop.animation.timing.TimingTargetAdapter;
//public class Botao extends JButton {
//
//    private Animator animator;
//    private float tamanhoDaAnimacao;
//    private Point ponto;
//    private int tamanhoDoAlvo;
//
//    private float alfa;
//    private Color corDeEfeito = new Color(255, 255, 255);
//
//    public Botao() {
//        setContentAreaFilled(false);
//        setBorder(new EmptyBorder(5, 0, 5, 0));
//        setBackground(Color.WHITE);
//        setCursor(new Cursor(Cursor.HAND_CURSOR));
//        setOpaque(true);
//
//        addMouseListener(new MouseAdapter() {
//            @Override
//            public void mousePressed(MouseEvent e) {
//                tamanhoDoAlvo = Math.max(getWidth(), getHeight() * 2);
//                tamanhoDaAnimacao = 0;
//                ponto = e.getPoint();
//                alfa = 0.5f;
//                if (animator.isRunning()) {
//                    animator.stop();
//
//                }
//                animator.start();
//            }
//
//        });
//
//        TimingTarget target = new TimingTargetAdapter() {
//            @Override
//            public void timingEvent(float fraction) {
//
//                if (fraction > 0.5f) {
//                    alfa = 1 - fraction;
//
//                }
//                tamanhoDaAnimacao = fraction * tamanhoDoAlvo;
//                repaint();
//            }
//        };
//        animator = new Animator(700, target);
//        //animator.setAcceleration(0.5f);
//        //animator.setDeceleration(0.5f);
//        //animator.setResolution(0);
//
//    }
//
//    @Override
//    protected void paintComponent(Graphics g) {
//        int comprimento = getWidth();
//        int altura = getHeight();
//
//        BufferedImage img = new BufferedImage(comprimento, altura, BufferedImage.TYPE_INT_ARGB);
//        Graphics2D graphics2D = img.createGraphics();
//        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//        graphics2D.setColor(getBackground());
//        graphics2D.fillRoundRect(0, 0, comprimento, altura, altura, altura);
//
//        if (ponto != null) {
//            graphics2D.setColor(corDeEfeito);
//            graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_ATOP, alfa));
//            graphics2D.fillOval((int) (ponto.x - tamanhoDaAnimacao / 2), (int) (ponto.y - tamanhoDaAnimacao / 2),
//                    (int) tamanhoDaAnimacao, (int) tamanhoDaAnimacao);
////            graphics2D.fillOval((int) (ponto.x - tamanhoDaAnimacao), (int) (ponto.y - tamanhoDaAnimacao / 2),
//            //                  (int) tamanhoDaAnimacao, (int) tamanhoDaAnimacao);
//        }
//
//        graphics2D.dispose();
//        g.drawImage(img, 0, 0, null);
//        super.paintComponent(g);
//    }
//
//}
package netcusoft.gestao_vendav2.view.componentes;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Botao extends JButton {
    public Botao() {
        setContentAreaFilled(false); // Desativa fundo padrao do JButton
        setOpaque(false); // Permite fundo personalizado que vou adicionar
        setBorder(new EmptyBorder(4, 10, 5, 10)); // Espaço para texto/ícone
        setBackground(new Color(0, 102, 204)); // Azul
        setForeground(Color.WHITE); // Texto branco
        //setText("LOGIN"); // Texto padrão (sobrescrito pelo palette)
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Desenha fundo azul arredondado
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());

        // Efeito de "pressionado" e para ficar como um botao normal e ganhar uma cor meio diferente
        if (getModel().isPressed()) {
            g2.setColor(getBackground().darker()); // Escurece o azul
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
        }

        g2.dispose();
        super.paintComponent(g); // Desenha texto e ícone
    }

    @Override
    protected void paintBorder(Graphics g) {
        // Não desenha borda padrão para manter o visual arredondado
    }

    @Override
    public void updateUI() {
        super.updateUI();
        setOpaque(false);
        setContentAreaFilled(false);
    }
}