package netcusoft.gestao_vendav2.view.util;

import javax.swing.JLayeredPane;
import javax.swing.SwingUtilities;
import net.miginfocom.swing.MigLayout;
import netcusoft.gestao_vendav2.view.componentes.Mensagem;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.triggers.TimingTrigger;

/**
 *
 * @author leonel
 */
public class MensagemUtil {

    private final JLayeredPane background;
    private final MigLayout layout;

    public MensagemUtil(JLayeredPane background, MigLayout layout) {
        this.background = background;
        this.layout = layout;
    }
     public void mostrarMensagem(Mensagem.TipoMensagem tipo, String mensagem) {
        Mensagem ms = new Mensagem();
        ms.mostrarMensagem(tipo, mensagem);

        TimingTarget entradaTarget = new TimingTargetAdapter() {
            @Override
            public void begin() {
                if (!ms.isMostra()) {
                    SwingUtilities.invokeLater(() -> {
                        background.add(ms, "pos 0.5al -150", 0); // Começa fora da janela
                        ms.setVisible(true);
                        background.revalidate();
                    });
                }
            }

            @Override
            public void timingEvent(float fraction) {
                float f = 150 * fraction; // Move de -150 para 0
                SwingUtilities.invokeLater(() -> {
                    layout.setComponentConstraints(ms, "pos 0.5al " + (int) (f - 150));
                    background.revalidate();
                });
            }

            @Override
            public void end() {
                SwingUtilities.invokeLater(() -> {
                    ms.setMostra(true);
                    background.revalidate();
                });
            }
        };

        Animator animatorEntrada = new Animator(500, entradaTarget);
        animatorEntrada.setAcceleration(0.5f);
        animatorEntrada.setDeceleration(0.5f);
        animatorEntrada.setResolution(0);
        animatorEntrada.start();

        // Animação de saída após 2 segundos
        new Thread(() -> {
            try {
                Thread.sleep(3000);
                SwingUtilities.invokeLater(() -> {
                    TimingTarget saidaTarget = new TimingTargetAdapter() {
                        @Override
                        public void timingEvent(float fraction) {
                            float f = 300 * fraction; // Move de 0 para -300
                            SwingUtilities.invokeLater(() -> {
                                layout.setComponentConstraints(ms, "pos 0.5al " + (int) (-f - 150));
                                background.revalidate();
                            });
                        }

                        @Override
                        public void end() {
                            SwingUtilities.invokeLater(() -> {
                                background.remove(ms);
                                background.revalidate();
                            });
                        }
                    };
                    Animator animatorSaida = new Animator(500, saidaTarget);
                    animatorSaida.setAcceleration(0.5f);
                    animatorSaida.setDeceleration(0.5f);
                    animatorSaida.start();
                });
            } catch (InterruptedException e) {
                System.err.println("Erro na thread de mensagem: " + e.getMessage());
            }
        }).start();
    }

//  codigo inicial mas com problema de nao desaparecer a mensagem na tela
//    public void mostrarMensagem(Mensagem.TipoMensagem tipo, String mensagem) {
//        Mensagem ms = new Mensagem();
//
//        ms.mostrarMensagem(tipo, mensagem);
//
//        TimingTarget target = new TimingTargetAdapter() {
//            @Override
//            public void begin() {
//                if (!ms.isMostra()) {
//                    background.add(ms, "pos 0.al 20", 0);
//                    ms.setVisible(true);
//                    //background.repaint();
//                    // Mensagem desaparece após 3 segundos
////        new Thread(() -> {
////            try {
////                Thread.sleep(3000); // tempo de exibição
////                SwingUtilities.invokeLater(() -> {
////                    background.remove(ms);
////                  background.revalidate();
////                    background.repaint();
////                });
////            } catch (InterruptedException e) {
////                e.printStackTrace();
////            }
////        }).start();
//               }
//
//            }
//
//            @Override
//            public void timingEvent(float fraction) {
//                float f;
//
//                if (ms.isMostra()) {
//                    f = 20 * (1f - fraction);
//
//                } else {
//                    f = 20 * fraction;
//                }
//                layout.setComponentConstraints(ms, "pos 0.5al " + (int) (f - 20));
//
//                //background.repaint();
//                background.revalidate();
//            }
//
//            @Override
//            public void end() {
//
//                if (ms.isMostra()) {
//                    background.remove(ms);
//                    // background.repaint();
//                    background.revalidate();
//                } else {
//                    ms.setMostra(true);
//                }
//
//            }
//
//        };
//
//        Animator animator = new Animator(250, target);
//        animator.setAcceleration(0.5f);
//        animator.setDeceleration(0.5f);
//        animator.setResolution(0);
//        animator.start();
//
//        new Thread(() -> {
//            try {
//                Thread.sleep(2000);
//
//            } catch (InterruptedException e) {
//                System.out.println(e);
//            }
//        }).start();
//
//
//
//    }

    public JLayeredPane getBackground() {
        return background;
    }

    public MigLayout getLayout() {
        return layout;
    }

}
