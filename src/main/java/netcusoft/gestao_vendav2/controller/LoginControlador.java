package netcusoft.gestao_vendav2.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Time;
import java.util.Optional;
import javax.swing.SwingUtilities;
import netcusoft.gestao_vendav2.model.entidade.Usuario;
import netcusoft.gestao_vendav2.model.servico.UsuarioServico;
import netcusoft.gestao_vendav2.view.formulario.Login;
import netcusoft.gestao_vendav2.view.componentes.Mensagem;
import netcusoft.gestao_vendav2.view.formulario.Dashboard;
import netcusoft.gestao_vendav2.view.componentes.PanelCarregar;
import netcusoft.gestao_vendav2.view.formulario.Login;

/**
 *
 * @author leonel
 */
public class LoginControlador implements ActionListener {

    private Login login;
    private UsuarioServico usuarioServico;

    public LoginControlador(Login login) {
        this.login = login;
        usuarioServico = new UsuarioServico();

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String acao = e.getActionCommand().toLowerCase();

        switch (acao) {
            case "login" ->
                login();
        }

    }

    private void login() {
        if (!validarCampo()) {
            return; //  Para aqui se os campos forem inválidos
        }
        //validarCampo();
        String email = login.getCampoDeTextoEmail().getText();
        String senha = String.valueOf(login.getCampoDeSenha().getPassword());
        String mensagem = usuarioServico.login(email, senha);

        //if (mensagem.startsWith("Email e Senha")) {
        if (mensagem.equalsIgnoreCase("Login feito com sucesso!")) {

            login.getMensagemUtil().mostrarMensagem(Mensagem.TipoMensagem.SUCESSO, mensagem);

            Optional<Object> usuario = usuarioServico.buscarPeloEmail(email);

            if (usuario.isPresent()) {
                new Thread(() -> {
                    try {
                        Thread.sleep(200);
                        SwingUtilities.invokeLater(() -> {
                            limpaCampo();
                            login.setVisible(false);

                            new Dashboard((Usuario) usuario.get()).setVisible(true);

                        });
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }).start();
            }

        } else {
            login.getMensagemUtil().mostrarMensagem(Mensagem.TipoMensagem.ERRO, mensagem);
        }

    }

    public boolean validarCampo() {
        String email = login.getCampoDeTextoEmail().getText();
        String senha = String.valueOf(login.getCampoDeSenha().getPassword());

        if (email.isBlank() || senha.isBlank()) {
            String mensagem = "Os campos são obrigatórios!";
            login.getMensagemUtil().mostrarMensagem(Mensagem.TipoMensagem.ERRO, mensagem);
//            throw new RuntimeException(mensagem);
            return false;

        }
        return true;
    }

    public void limpaCampo() {
        login.getCampoDeTextoEmail().setText("");
        login.getCampoDeSenha().setText("");

    }
}
