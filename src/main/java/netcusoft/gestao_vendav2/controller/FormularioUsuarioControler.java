package netcusoft.gestao_vendav2.controller;


import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.apache.commons.io.IOUtils;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;


import java.awt.Color;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;

import java.io.IOException;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import netcusoft.gestao_vendav2.model.entidade.Permissao;
import netcusoft.gestao_vendav2.model.entidade.PermissaoUsuario;
import netcusoft.gestao_vendav2.model.entidade.Usuario;
import netcusoft.gestao_vendav2.model.servico.PDFRelatorio;
import netcusoft.gestao_vendav2.model.servico.PermissaoServico;
import netcusoft.gestao_vendav2.model.servico.UsuarioServico;
import netcusoft.gestao_vendav2.view.formulario.PanelUsuario;
import netcusoft.gestao_vendav2.view.modelo.TabelaModeloUsuario;

public class FormularioUsuarioControler implements ActionListener, MouseListener {

    private PanelUsuario formularioUsuario;
    UsuarioServico usuarioServico;
    private PermissaoServico permissaoServico;
    private TabelaModeloUsuario tabelaModeloUsuario;
    private List<Usuario> usuarios;
    private Long atualizarUsuario;
    private String urlFoto;
    private Usuario usuario;
    private Long usuarioLogado;

    public FormularioUsuarioControler(PanelUsuario formularioUsuario) {
        this.formularioUsuario = formularioUsuario;
        usuarioServico = new UsuarioServico();
        permissaoServico = new PermissaoServico();
        this.usuarioLogado = formularioUsuario.getUsuarioId();

        atualizarTabela();
    }
    private final long PERMISSAO_ID_PARA_SALVAR_USUARIO = 1L;
    private final long PERMISSAO_ID_PARA_SOMENTE_TEU = 2;
    private final long PERMISSAO_BUSCAR_TODOS = 3;
    private final long PERMISSAO_ID_REMOVE = 4;
    private final long PERMISSAO_ID_PARA_SALVAR_PERMISSAO = 16;

    private void atualizarTabela() {
        usuarios = usuarioServico.buscarTodos();
        tabelaModeloUsuario = new TabelaModeloUsuario(usuarios);
        formularioUsuario.getTabelaUsuarios().setModel(tabelaModeloUsuario);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String acao = e.getActionCommand().toLowerCase();
        System.out.println(acao);
        switch (acao) {
            case "adicionar" -> {
                try {
                    mostrarTela("CADASTRAR USUÁRIO");
                } catch (IOException ex) {
                    System.getLogger(FormularioUsuarioControler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }

            }
            case "atualizar" -> {
                try {
                    atualizarTela("ATUALIZAR USUÁRIO");
                } catch (IOException ex) {
                    System.getLogger(FormularioUsuarioControler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
            case "salvar" -> {
                salvarUsuario();
            }
            case "permissao" -> {
                try {
                    permissao();
                } catch (IOException ex) {
                    System.getLogger(FormularioUsuarioControler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }

            case "salvarpermissao" -> {
                salvarPermissao();
            }

            case "seleciona" -> {

                escolherArquivo();
            }
            case "remover" -> {
                try {
                    remover();
                } catch (IOException ex) {
                    System.getLogger(FormularioUsuarioControler.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
            case "imprimir"->{
              try {
        PDFRelatorio pdfRelatorio = new PDFRelatorio();
        Usuario usuarioLogadoObj = usuarioServico.buscarPeloId(usuarioLogado)
                .orElseThrow(() -> new RuntimeException("Usuário logado não encontrado"));

        List<Usuario> todosUsuarios = usuarioServico.buscarTodos();

        pdfRelatorio.gerarPDFUsuarios(
                todosUsuarios, 
                usuarioLogadoObj.getNome(), 
                usuarioLogadoObj.getEmail()
        );

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(formularioUsuario, "Erro ao gerar PDF: " + ex.getMessage());
        ex.printStackTrace();
    }
            }

        }

    }

    private void mostrarTela(String titulo) throws IOException {
        permissaoServico.validarPermissao(PERMISSAO_ID_PARA_SALVAR_USUARIO, usuarioLogado);
        limparCampoUsuario();
        limparMensagem();
        formularioUsuario.getDialogUsuario().pack();
        formularioUsuario.getDialogUsuario().setLocationRelativeTo(null);
        formularioUsuario.getDialogUsuario().setVisible(true);
        formularioUsuario.getLabelTitulo().setText(titulo);
    }

    private void atualizarTela(String titulo) throws IOException {
        permissaoServico.validarPermissao(PERMISSAO_ID_PARA_SALVAR_USUARIO, usuarioLogado);
        if (usuario == null) {
            String mensagem = "Selecione o usuário a atualizar!";
            JOptionPane.showMessageDialog(null, mensagem, "Falha na atualização", JOptionPane.ERROR_MESSAGE);
            throw new RuntimeException(mensagem);
        }
        limparMensagem();
        formularioUsuario.getDialogUsuario().pack();
        formularioUsuario.getDialogUsuario().setLocationRelativeTo(null);
        formularioUsuario.getDialogUsuario().setVisible(true);
        formularioUsuario.getLabelTitulo().setText(titulo);
        preencherFormularioDeCadastro(usuario);
    }

    private void salvarUsuario() {
        String nome = formularioUsuario.getTxtUsuario().getText();
        String email = formularioUsuario.getTxtEmail().getText();
        String senha = formularioUsuario.getTxtSenha().getText();
        String perfil = formularioUsuario.getComboPerfil().getSelectedItem().toString();

        //urlfoto = formularioUsuario.getTxtFoto().getText();
        validacaoTexto(nome);
        validacaoTexto(email);
        validacaoTexto(senha);
        validacaoPerfil();
        // validacaoTexto(urlfoto);

        try {
            Usuario usuario = Usuario.builder()
                    .id(atualizarUsuario)
                    .nome(nome)
                    .email(email)
                    .senha(senha)
                    .perfil(perfil)
                    .foto(urlFoto)
                    .estado(formularioUsuario.getRadioAtivo().isSelected())
                    .dataCriacao(LocalDateTime.now())
                     //.ultimoLogin(LocalDateTime.now())

                    .build();

            boolean resultado = usuarioServico.salvar(usuario);
            if (resultado) {
                mensagem(true, "Usuário cadastrado com sucesso");
                limparCampoUsuario();
                usuarios = usuarioServico.buscarTodos();

            } else {
                mensagem(false, "Falha ao cadastrar o usuário");
            }
            // mensagem(true, senha);
        } catch (Exception e) {
            // System.out.println(e);
            mensagem(false, e.getMessage());
        }
    }

    private void validacaoTexto(String texto) {
        if (texto == null || texto.isBlank()) {
            String mensagem = "Todos campos são obrigatórios!";
            mensagem(false, mensagem);
            throw new RuntimeException(mensagem + "Erro no metodo validação texto");
        }
    }

    private void validacaoPerfil() {
        if (formularioUsuario.getComboPerfil().getSelectedIndex() < 1) {
            String mensagem = "O perfil é obrigatório!";
            mensagem(false, mensagem);
            throw new RuntimeException(mensagem + " Erro no metódo validacao Perfil");
        }
    }

    private void mensagem(Boolean bool, String mensagem) {
        if (bool) {
            formularioUsuario.getLabelMensagem().setBackground(Color.decode("#458B649"));
        } else {
            formularioUsuario.getLabelMensagem().setBackground(Color.decode("#D50000"));
        }

        formularioUsuario.getLabelMensagem().setOpaque(true);
        formularioUsuario.getLabelMensagem().setText(mensagem);
    }

    private void limparMensagem() {
        formularioUsuario.getLabelMensagem().setBackground(Color.WHITE);
        formularioUsuario.getLabelMensagem().setOpaque(false);
    }
    private void escolherArquivo() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Imagens Apenas (PNG, JPG)", "png", "jpg", "jpeg"
        ));

        int retorno = fileChooser.showDialog(null, "Selecionar Foto");

        if (retorno == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile().getAbsoluteFile();
            String caminho = file.getAbsolutePath().toLowerCase();

            // Verificação da extensão, nem sei se e necessario porque o FileFilter ja filta para mim
            if (caminho.endsWith(".png") || caminho.endsWith(".jpg") || caminho.endsWith(".jpeg")) {
                urlFoto = caminho;
                formularioUsuario.getTxtFoto().setText(urlFoto);
            } else {
                JOptionPane.showMessageDialog(null, "Extensão inválida! Apenas PNG e JPG são aceites.");
            }
        }
    }

    private void limparCampoUsuario() {
        formularioUsuario.getTxtUsuario().setText("");
        formularioUsuario.getTxtEmail().setText("");
        formularioUsuario.getTxtSenha().setText("");
        formularioUsuario.getTxtFoto().setText("");
        formularioUsuario.getComboPerfil().setSelectedIndex(0);
        formularioUsuario.getRadioAtivo().setSelected(true);
        urlFoto = "";
        atualizarUsuario = null;
        atualizarTabela();
    }

    private void preencherFormularioDeCadastro(Usuario usuario) {
        atualizarUsuario = usuario.getId();
        formularioUsuario.getTxtUsuario().setText(usuario.getNome());
        formularioUsuario.getTxtEmail().setText(usuario.getEmail());
        formularioUsuario.getTxtSenha().setText("");
        formularioUsuario.getTxtFoto().setText(usuario.getFoto());
        if (usuario.getPerfil().equalsIgnoreCase("admin")) {
            formularioUsuario.getComboPerfil().setSelectedIndex(1);
        } else {
            formularioUsuario.getComboPerfil().setSelectedIndex(2);
        }
        if (usuario.getEstado()) {
            formularioUsuario.getRadioAtivo().setSelected(true);
        } else {
            formularioUsuario.getRadioInativo().setSelected(true);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        int linha = formularioUsuario.getTabelaUsuarios().getSelectedRow();
        //usuario = usuarios.get(linha);
        //atualizarUsuario=usuario.getId();
        //preencherFormularioDeCadastro(usuario);
        if (linha >= 0) {
            usuario = usuarios.get(linha);
            preencherFormularioDeCadastro(usuario);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    private void remover() throws IOException {
        permissaoServico.validarPermissao(PERMISSAO_ID_REMOVE, usuarioLogado);
        if (usuario == null) {
            String mensagem = "Selecione um usuário  na tabela!";
            JOptionPane.showMessageDialog(null, mensagem, "Falha na remoção", JOptionPane.ERROR_MESSAGE);
            throw new RuntimeException(mensagem);
        }
        int confirmar = JOptionPane.showConfirmDialog(null, "Deseja realmente remover este usuário?\n\n"
                + " Nome: " + usuario.getNome().toUpperCase(), " Remover usuario? ", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            boolean resultado = usuarioServico.remover(usuario.getId());
            if (resultado) {
                JOptionPane.showMessageDialog(null, "Usuário removido com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                atualizarTabela();
            } else {
                JOptionPane.showMessageDialog(null, "Falha ao remover usuário!", "Falha ", JOptionPane.ERROR_MESSAGE);
            }
        }

    }

    private void permissao() throws IOException {
        permissaoServico.validarPermissao(PERMISSAO_ID_PARA_SALVAR_USUARIO, usuarioLogado);
        if (atualizarUsuario == null) {
            String mensagem = "Selecione o usuário que deseja ver suas permissões!";
            JOptionPane.showMessageDialog(null, mensagem);
            throw new RuntimeException(mensagem);
        }
        limpaPermissoes();
        preencherPermissao();
        formularioUsuario.getDialogPermissao().pack();
        formularioUsuario.getDialogPermissao().setLocationRelativeTo(null);
        formularioUsuario.getDialogPermissao().setVisible(true);

    }

    private void limpaPermissoes() {
        List<JCheckBox> lista = formularioUsuario.listachecks();
        for (JCheckBox checkBox : lista) {
            checkBox.setSelected(false);
        }

    }

    private void preencherPermissao() throws IOException {
        List<JCheckBox> lista = formularioUsuario.listachecks();

        Map<String, JCheckBox> map = new HashMap<>();
        for (JCheckBox checkBox : lista) {
            map.put(checkBox.getName(), checkBox);
        }
        permissaoServico.buscarTodasPermissaoUsuario(atualizarUsuario)
                .stream()
                .forEach(p -> {

                    Optional<Permissao> permissaoOp = permissaoServico.buscarPermissaoPeloId(p.getPermissaoId());
                    if (permissaoOp.isPresent()) {
                        Permissao permissao = permissaoOp.get();
                        JCheckBox checkBox = map.get(permissao.getNome());

                        if (checkBox != null) {
                            checkBox.setToolTipText(permissao.getDescricao());
                            checkBox.setSelected(true);
                        }
                    }
                });
    }
    

    private void salvarPermissao() {
    try {
        Long usuarioId = atualizarUsuario;
        List<JCheckBox> checkBoxs = formularioUsuario.listachecks();

        List<PermissaoUsuario> adicionaPermissao = new ArrayList<>();
        List<PermissaoUsuario> removePermissao = new ArrayList<>();

        for (JCheckBox checkBox : checkBoxs) {
            String nome = checkBox.getName();
            Optional<Permissao> permissoes = permissaoServico.buscarPermissaoPeloNome(nome);

            if (permissoes.isPresent()) {
                Permissao permissao = permissoes.get();
                PermissaoUsuario permissaoUsuario = PermissaoUsuario.builder()
                        .permissaoId(permissao.getId())
                        .usuarioId(usuarioId)
                        .build();

                if (checkBox.isSelected()) {
                    adicionaPermissao.add(permissaoUsuario);
                } else {
                    removePermissao.add(permissaoUsuario);
                }
            }
        }

        // Salvar apenas novas permissões
        for (PermissaoUsuario pu : adicionaPermissao) {
            if (permissaoServico.buscarPermissaoUsuario(pu).isEmpty()) {
                permissaoServico.salva(pu);
            }
        }

        // Remover apenas permissões existentes
        for (PermissaoUsuario pu : removePermissao) {
            if (permissaoServico.buscarPermissaoUsuario(pu).isPresent()) {
                permissaoServico.remover(pu);
            }
        }

        JOptionPane.showMessageDialog(
                formularioUsuario.getDialogPermissao(), // garante que aparece no topo
                "Permissão alterada com sucesso!"
        );

    } catch (IOException | SQLException ex) {
        JOptionPane.showMessageDialog(
                formularioUsuario.getDialogPermissao(),
                "Erro ao alterar permissão: " + ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
        ex.printStackTrace();
    }
}
   public void gerarRelatorioUsuariosPDF(String usuarioGerador) {
    try {
        List<Usuario> usuarios = usuarioServico.buscarTodos();
        // Selecionar local para salvar
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Salvar Relatório PDF");
        fileChooser.setSelectedFile(new File("ListaUsuarios.pdf"));
        int userSelection = fileChooser.showSaveDialog(null);
        if (userSelection != JFileChooser.APPROVE_OPTION) return;
        File arquivo = fileChooser.getSelectedFile();

        // Criar documento PDF
        Document document = new Document(PageSize.A4, 50, 50, 50, 50);
        PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(arquivo));
        document.open();

        // ---------------- LOGO CENTRALIZADA ----------------
        InputStream logoStream = getClass().getResourceAsStream("/icons/NetCusoft.png");
        if (logoStream != null) {
            Image logo = Image.getInstance(IOUtils.toByteArray(logoStream));
            logo.scaleToFit(120, 120);
            logo.setAlignment(Element.ALIGN_CENTER);
            document.add(logo);
        }

        // ---------------- TITULO ----------------
        Paragraph titulo = new Paragraph("Relatório de Usuários", 
                new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD, BaseColor.BLACK));
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.setSpacingAfter(10f);
        document.add(titulo);

        // ---------------- SUBTÍTULOS ----------------
        String dataEmissao = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        Paragraph subtitulo = new Paragraph(
                "Emitido por: " + usuarioGerador + " | Data: " + dataEmissao + " | Sistema: NetCuSoft",
                new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.DARK_GRAY));
        subtitulo.setAlignment(Element.ALIGN_CENTER);
        subtitulo.setSpacingAfter(20f);
        document.add(subtitulo);

        // ---------------- TABELA ----------------
        JTable tabelaUsuarios = formularioUsuario.getTabelaUsuarios();
        int colunas = tabelaUsuarios.getColumnCount();
        PdfPTable tabelaPDF = new PdfPTable(colunas + 1); // +1 para coluna do ID
        tabelaPDF.setWidthPercentage(100);
        tabelaPDF.setSpacingBefore(10f);
        tabelaPDF.setSpacingAfter(20f);

        // Cabeçalho da tabela com estilo moderno
        String[] nomesColunas = new String[colunas + 1];
        nomesColunas[0] = "ID";
        for (int i = 0; i < colunas; i++) {
            nomesColunas[i + 1] = tabelaUsuarios.getColumnName(i);
        }

        for (String coluna : nomesColunas) {
            PdfPCell celula = new PdfPCell(new Phrase(coluna, 
                    new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, BaseColor.WHITE)));
            celula.setBackgroundColor(new BaseColor(18, 81, 145)); // Azul escuro
            celula.setHorizontalAlignment(Element.ALIGN_CENTER);
            celula.setPadding(6f);
            tabelaPDF.addCell(celula);
        }

        // Linhas alternadas (zebra)
        BaseColor corLinha = new BaseColor(240, 240, 240); // Cinza claro
        for (int i = 0; i < tabelaUsuarios.getRowCount(); i++) {
            // ID
            PdfPCell celulaId = new PdfPCell(new Phrase(String.valueOf(i + 1)));
            celulaId.setHorizontalAlignment(Element.ALIGN_CENTER);
            celulaId.setBackgroundColor(i % 2 == 0 ? BaseColor.WHITE : corLinha);
            celulaId.setPadding(5f);
            tabelaPDF.addCell(celulaId);

            for (int j = 0; j < colunas; j++) {
                Object valor = tabelaUsuarios.getValueAt(i, j);
                PdfPCell celula = new PdfPCell(new Phrase(valor != null ? valor.toString() : ""));
                celula.setHorizontalAlignment(Element.ALIGN_CENTER);
                celula.setPadding(5f);
                celula.setBackgroundColor(i % 2 == 0 ? BaseColor.WHITE : corLinha);
                tabelaPDF.addCell(celula);
            }
        }

        document.add(tabelaPDF);

        // ---------------- RODAPÉ ----------------
        Paragraph rodape = new Paragraph(
                "Total de usuários: " + tabelaUsuarios.getRowCount() + 
                " | Direitos reservados © NetCuSoft 2025 | Desenvolvido por Leonel Cumbane",
                new Font(Font.FontFamily.HELVETICA, 9, Font.ITALIC, BaseColor.GRAY));
        rodape.setAlignment(Element.ALIGN_CENTER);
        rodape.setSpacingBefore(10f);
        document.add(rodape);

        document.close();
        writer.close();

        JOptionPane.showMessageDialog(null, 
                "PDF gerado com sucesso!\nLocal: " + arquivo.getAbsolutePath(),
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erro ao gerar PDF: " + ex.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
    }
}


}
