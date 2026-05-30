package netcusoft.gestao_vendav2.view.componentes;

import java.awt.Color;
import java.awt.Dimension;

import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.io.File;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import netcusoft.gestao_vendav2.model.entidade.Usuario;
import netcusoft.gestao_vendav2.view.evento.EventoDoMenuPressionado;
import netcusoft.gestao_vendav2.view.modelo.ModelMenu;
//import netcusoft.gestao_vendav2.view.modelo.ModelMenu;
import static netcusoft.gestao_vendav2.view.modelo.ModelMenu.TipoMenu;

/**
 *
 * @author leonel
 */
public class MenuDashboard extends javax.swing.JPanel {

    private EventoDoMenuPressionado evento;
    private Usuario usuario;
    AvatarComponent avatarComponent;
    Avatar avatar;

    public MenuDashboard() {
       
        initComponents();
        setOpaque(false);
        // coloquei por causa do repaint no do MyListMenu
        //setDoubleBuffered(true);
        myListMenu1.setOpaque(false);
        inicializar();
        //inicializarFotoDePerfil(usuario);
           inicializarAvatarPadrao();

    }

    public void addEventMenu(EventoDoMenuPressionado evento) {
        this.myListMenu1.addEventoMenu(evento);
    }

    private void inicializar() {

        myListMenu1.adicionarItem(new ModelMenu("dashboard", "Dashboard", TipoMenu.MENU));
        myListMenu1.adicionarItem(new ModelMenu("produto", "Produtos", TipoMenu.MENU));
        myListMenu1.adicionarItem(new ModelMenu("stock", "Estoque", TipoMenu.MENU));
        myListMenu1.adicionarItem(new ModelMenu("vendas", "Vendas", TipoMenu.MENU));
        myListMenu1.adicionarItem(new ModelMenu("cliente", "Clientes", TipoMenu.MENU));
        myListMenu1.adicionarItem(new ModelMenu("usuario", "Usuários", TipoMenu.MENU));

        myListMenu1.adicionarItem(new ModelMenu("", "", TipoMenu.VAZIO));
        myListMenu1.adicionarItem(new ModelMenu("    ", "Ajuda", TipoMenu.TITULO));
        myListMenu1.adicionarItem(new ModelMenu("definicoes", "Definições ", TipoMenu.MENU));
        myListMenu1.adicionarItem(new ModelMenu("relatorio", "Relatório de Vendas", TipoMenu.MENU));
        myListMenu1.adicionarItem(new ModelMenu("contacto", "Contacte-nos", TipoMenu.MENU));
        //myListMenu1.adicionarItem(new ModelMenu("", "", TipoMenu.VAZIO));
        myListMenu1.adicionarItem(new ModelMenu("sair", "Sair", TipoMenu.MENU));
    }
//    public void inicializarFotoDePerfil(Usuario usuario) {
//    labelNomeUsuario.setText(usuario.getNome());
//
//    if (usuario.getFoto() != null && !usuario.getFoto().isBlank()) {
//        atualizarAvatar(usuario.getFoto());
//    } else {
//        // Caso não tenha foto, mantém a padrão
//        avatar.setImage(new ImageIcon(getClass().getResource("/icons/CEOavatar.jpg")));
//        avatarComponent.repaint();
//    }
//}

    
    
            //Super operacional mas tenho nova sugestao
//    public void inicializarFotoDePerfil(Usuario usuario) {
//    labelNomeUsuario.setText(usuario.getNome());
//    if (usuario.getFoto() != null) {
//        try {
//            File file = new File(usuario.getFoto());
//            if (file.isFile()) {
//                ImageIcon icon = new ImageIcon(file.getAbsolutePath());
//                Image img = icon.getImage().getScaledInstance(
//                        avatar.getWidth(),
//                        avatar.getHeight(),
//                        Image.SCALE_SMOOTH
//                );
//                avatar.setImage(new ImageIcon(img));
//                avatarComponent.repaint();
//            }
//        } catch (Exception e) {
//            System.out.println("Erro ao carregar foto do usuário: " + e.getMessage());
//        }
//    }
//}
    
    
    

        //SUper operacional mas tenho uma sugestao
//    public void inicializarFotoDePerfil(Usuario usuario) {
//               labelNomeUsuario.setText(usuario.getNome());
//        if (usuario.getFoto() != null) {
//            try {
//                File file = new File(usuario.getFoto());
//                if (file.isFile()) {
//                    ImageIcon icon = new ImageIcon(file.getAbsolutePath());
//                    avatar.setImage(icon);
//                    avatarComponent.repaint();
//
//                }
//            } catch (Exception e) {
//                System.out.println(e.getMessage()+"Erro ao carregar foto do usuario!");
//            }
//        }
//    }
//
//    
//    public void atualizarAvatar(String caminhoFoto) {
//    try {
//        File file = new File(caminhoFoto);
//        if (file.isFile()) {
//            ImageIcon icon = new ImageIcon(file.getAbsolutePath());
//
//            // Redimensiona a imagem para caber no avatar
//            Image img = icon.getImage().getScaledInstance(
//                    avatar.getWidth(),
//                    avatar.getHeight(),
//                    Image.SCALE_SMOOTH
//            );
//
//            avatar.setImage(new ImageIcon(img));
//            avatarComponent.repaint();
//        } else {
//            System.out.println("Arquivo não encontrado: " + caminhoFoto);
//        }
//    } catch (Exception e) {
//        System.out.println("Erro ao carregar imagem do usuário: " + e.getMessage());
//    }
//}
    
    
// SUper operacional mas tenho nova sugestao
//    public void atualizarAvatar(String caminhoFoto) {
//        try {
//            File file = new File(caminhoFoto);
//            if (file.isFile()) {
//                ImageIcon icon = new ImageIcon(file.getAbsolutePath());
//                avatar.setImage(icon);   // avatar = instância de Avatar
//                avatarComponent.repaint();
//            }
//        } catch (Exception e) {
//            System.out.println("Erro ao carregar imagem do usuário: " + e.getMessage());
//        }
//    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D graphics2D = (Graphics2D) g;
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        GradientPaint gradientPaint = new GradientPaint(0, 0, Color.decode("#1CB5E0"), 0, getHeight(), Color.decode("#000046"));
        graphics2D.setPaint(gradientPaint);

        graphics2D.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        graphics2D.fillRect(getWidth() - 20, 0, getWidth(), getHeight());
        //super.paintComponent(g);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        avatar1 = new netcusoft.gestao_vendav2.view.componentes.Avatar();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        labelNomeUsuario = new javax.swing.JLabel();
        menuPanel1 = new netcusoft.gestao_vendav2.view.componentes.MenuPanel();
        jSeparator2 = new javax.swing.JSeparator();
        myListMenu1 = new netcusoft.gestao_vendav2.view.componentes.MyListMenu<>();

        setName(""); // NOI18N

        jPanel1.setOpaque(false);

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("NetCusoft");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1))
        );

        labelNomeUsuario.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        labelNomeUsuario.setForeground(new java.awt.Color(255, 255, 255));
        labelNomeUsuario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelNomeUsuario.setText("Leonel Cumbane");
        labelNomeUsuario.setMaximumSize(new java.awt.Dimension(132, 15));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jSeparator1)
            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(myListMenu1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addComponent(labelNomeUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(menuPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelNomeUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(myListMenu1, javax.swing.GroupLayout.DEFAULT_SIZE, 368, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents
 // Inicializa avatar e avatarComponent com imagem padrão
    private void inicializarAvatarPadrao() {
        avatar = new Avatar();
        avatar.setWidth(120);
        avatar.setHeight(120);
        avatar.setBorderSize(0);
        avatar.setBorderColor(new Color(0, 0, 0));

        avatarComponent = new AvatarComponent(avatar);
        avatarComponent.setPreferredSize(new Dimension(130, 130));
        add(avatarComponent);

        usarFotoPadrao(); // garante que sempre tenha uma imagem inicial
    }
    private void garantirAvatar() {
        if (avatar == null) {
            avatar = new Avatar();
            avatar.setWidth(120);
            avatar.setHeight(120);
            avatar.setBorderSize(0);
            avatar.setBorderColor(new Color(0, 0, 0));
        }
        if (avatarComponent == null) {
            avatarComponent = new AvatarComponent(avatar);
            avatarComponent.setPreferredSize(new Dimension(130, 130));
            add(avatarComponent);
            revalidate();
            repaint();
        }
    }
// Define a imagem padrão do avatar
    private void usarFotoPadrao() {
        garantirAvatar();
        try {
            URL url = getClass().getResource("/icons/CEOavatar.jpg");
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(
                        avatar.getWidth(),
                        avatar.getHeight(),
                        Image.SCALE_SMOOTH
                );
                avatar.setImage(new ImageIcon(img));
                avatarComponent.repaint();
            } else {
                System.out.println("Imagem padrão não encontrada!");
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar imagem padrão: " + e.getMessage());
        }
    } 
// Inicializa a foto de perfil do usuário ao logar
    public void inicializarFotoDePerfil(Usuario usuario) {
        garantirAvatar();
        labelNomeUsuario.setText(usuario.getNome());

        try {
            String fotoCaminho = usuario.getFoto();
            if (fotoCaminho != null && !fotoCaminho.isBlank()) {
                File file = new File(fotoCaminho);
                if (file.isFile()) {
                    atualizarAvatar(fotoCaminho);
                    return;
                } else {
                    System.out.println("Foto do usuário não encontrada, usando padrão.");
                }
            }
            // Se não houver foto definida ou arquivo inválido
            usarFotoPadrao();
        } catch (Exception e) {
            System.out.println("Erro ao inicializar foto do usuário: " + e.getMessage());
            usarFotoPadrao();
        }
    }
// Atualiza a imagem do avatar com caminho fornecido
    public void atualizarAvatar(String caminhoFoto) {
        garantirAvatar();
        try {
            File file = new File(caminhoFoto);
            if (file.isFile()) {
                ImageIcon icon = new ImageIcon(file.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(
                        avatar.getWidth(),
                        avatar.getHeight(),
                        Image.SCALE_SMOOTH
                );
                avatar.setImage(new ImageIcon(img));
                avatarComponent.repaint();
            } else {
                System.out.println("Arquivo não encontrado: " + caminhoFoto);
                usarFotoPadrao();
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar imagem do usuário: " + e.getMessage());
            usarFotoPadrao();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private netcusoft.gestao_vendav2.view.componentes.Avatar avatar1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel labelNomeUsuario;
    private netcusoft.gestao_vendav2.view.componentes.MenuPanel menuPanel1;
    private netcusoft.gestao_vendav2.view.componentes.MyListMenu<String> myListMenu1;
    // End of variables declaration//GEN-END:variables
}
