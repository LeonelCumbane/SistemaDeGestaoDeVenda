package netcusoft.gestao_vendav2.view.componentes;

import java.awt.Component;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListCellRenderer;
import javax.swing.SwingUtilities;
import netcusoft.gestao_vendav2.view.evento.EventoDoMenuPressionado;
import netcusoft.gestao_vendav2.view.modelo.*;//ModelMenu;

public class MyListMenu<E extends Object> extends JList<E> {

    private DefaultListModel model;
    private int selecinadoIndex = -1;
    private int overIndex = -1;
    private EventoDoMenuPressionado evento;

    public MyListMenu() {
        setOpaque(true);
        model = new DefaultListModel();
        setModel(model);

//        addMouseListener(new MouseAdapter() {
//            @Override
//            public void mousePressed(MouseEvent e) {
//                if (SwingUtilities.isLeftMouseButton(e)) {
//
//                    int index = locationToIndex(e.getPoint());
//                    Object o = model.getElementAt(index);
//
//                    if (o instanceof ModelMenu) {
//                        ModelMenu menuModelo = (ModelMenu) o;
//
//                        if (menuModelo.getTipoMenu() == ModelMenu.TipoMenu.MENU) {
//                            selecinadoIndex = index;
//                        }
//                    }
//                    repaint();
//
//                }
//            }
//
//            @Override
//            public void mouseExited(MouseEvent e) {
//                overIndex = -1;
//                repaint();
//            }
//        });
        // amigo
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    int index = locationToIndex(e.getPoint());
                    if (index > -1 && index < model.getSize()) { // Verificação de segurança que a Internet propos
                        Object o = model.getElementAt(index);
                        if (o instanceof ModelMenu) {
                            ModelMenu menuModelo = (ModelMenu) o;
                            if (menuModelo.getTipoMenu() == ModelMenu.TipoMenu.MENU) {
                                int oldSelectedIndex = selecinadoIndex; // Armazena o índice anterior pois vou usar la em frente
                                selecinadoIndex = index;
                                if (evento != null) {
                                    evento.selecionado(index);
                                }
                                // Redesenha a célula clicada
                                repaint(getCellBounds(index, index));
                                // Redesenha a célula anteriormente selecionada, se diferente
                                if (oldSelectedIndex != -1 && oldSelectedIndex != index) {
                                    repaint(getCellBounds(oldSelectedIndex, oldSelectedIndex));
                                }
                            }
                        }
                    }
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (overIndex != -1) { // Só redesenha se havia hover
                    int oldOverIndex = overIndex;
                    overIndex = -1;
                    repaint(getCellBounds(oldOverIndex, oldOverIndex));
                }
            }
        });
//        addMouseMotionListener(new MouseMotionAdapter() {
//            @Override
//            public void mouseMoved(MouseEvent e) {
//                int index = locationToIndex(e.getPoint());
//
//                if (index >= 0 && index < model.getSize()) {   // <-- checagem de segurança
//                    Object o = model.getElementAt(index);
//
//                    if (o instanceof ModelMenu) {
//                        ModelMenu menuModelo = (ModelMenu) o;
//
//                        if (menuModelo.getTipoMenu() == ModelMenu.TipoMenu.MENU) {
//                            overIndex = index;
//                        }
//                    }
//                    repaint();
//                }
//            }
//        });
        // friend
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int index = locationToIndex(e.getPoint());
                if (index > -1 && index < model.getSize()) { // Verificação de segurança
                    Object o = model.getElementAt(index);
                    if (o instanceof ModelMenu) {
                        ModelMenu menuModelo = (ModelMenu) o;
                        if (menuModelo.getTipoMenu() == ModelMenu.TipoMenu.MENU) {
                            if (index != overIndex) { // Só redesenha se o índice mudou
                                int oldOverIndex = overIndex; // Armazena o índice anterior
                                overIndex = index;
                                // Redesenha a celula atual
                                repaint(getCellBounds(index, index));
                                // Redesenha a celula anterior, se e que existia
                                if (oldOverIndex != -1) {
                                    repaint(getCellBounds(oldOverIndex, oldOverIndex));
                                }
                            }
                        } else {
                            // Se não for MENU, limpa hover
                            if (overIndex != -1) {
                                int oldOverIndex = overIndex;
                                overIndex = -1;
                                repaint(getCellBounds(oldOverIndex, oldOverIndex));
                            }
                        }
                    }
                } else {
                    // Se o mouse está fora da lista, limpa hover
                    if (overIndex != -1) {
                        int oldOverIndex = overIndex;
                        overIndex = -1;
                        repaint(getCellBounds(oldOverIndex, oldOverIndex));
                    }
                }
            }
        });

    }
//    private long lastRepaintTime = 0;
//private static final long REPAINT_DELAY_MS = 0; // 50ms delay
// // friend, para ajudar a robustez e evitar flicker 
//@Override
//public void repaint(Rectangle r) {
//    long currentTime = System.currentTimeMillis();
//    if (currentTime - lastRepaintTime > REPAINT_DELAY_MS) {
//        super.repaint(r);
//        lastRepaintTime = currentTime;
//    }
//}

    @Override
    public ListCellRenderer<? super E> getCellRenderer() {

        return new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                ModelMenu modelMenu = null;

                if (value instanceof ModelMenu) {
                    modelMenu = (ModelMenu) value;

                } else {
                    modelMenu = new ModelMenu("", value + "", ModelMenu.TipoMenu.VAZIO);
                }
                Item item = new Item(modelMenu);
                item.setSelecionado(selecinadoIndex == index);
                item.setOver(overIndex == index);

                return item;
            }

        };
    }

    public void adicionarItem(ModelMenu modelMenu) {
        model.addElement(modelMenu);  // Adiciona o item ao modelo
        if (modelMenu.getNome().equalsIgnoreCase("Dashboard")) {
            selecinadoIndex = model.size() - 1;
        }

    }

    public void addEventoMenu(EventoDoMenuPressionado evento) {
this.evento=evento;

    }
}
