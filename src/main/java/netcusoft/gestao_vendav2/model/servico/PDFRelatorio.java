package netcusoft.gestao_vendav2.model.servico;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.itextpdf.text.pdf.draw.LineSeparator;
import java.awt.Desktop;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import netcusoft.gestao_vendav2.model.entidade.Usuario;
import org.apache.commons.io.IOUtils;

public class PDFRelatorio {

    // Evento para mostrar número da página no rodapé
    static class FooterPageEvent extends PdfPageEventHelper {

        Font rodapeFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.ITALIC, BaseColor.DARK_GRAY);

        @Override
        public void onEndPage(PdfWriter writer, Document document) {
            PdfPTable footer = new PdfPTable(1);
            footer.setTotalWidth(527);
            footer.setLockedWidth(true);
            footer.getDefaultCell().setBorder(Rectangle.NO_BORDER);
            footer.getDefaultCell().setHorizontalAlignment(Element.ALIGN_LEFT);
            footer.addCell(new Phrase("Página " + writer.getPageNumber(), rodapeFont));
            footer.writeSelectedRows(0, -1, 34, 30, writer.getDirectContent());
        }
    }

    public void gerarPDFUsuarios(List<Usuario> usuarios, String nomeUsuarioLogado, String emailUsuarioLogado) {
        Document document = new Document(PageSize.A4, 36, 36, 90, 36);
        try {
            // ------------------- ESCOLHER LOCAL PARA SALVAR -------------------
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Salvar PDF");
            fileChooser.setSelectedFile(new File("Lista_dos_Usuarios.pdf"));
            int userSelection = fileChooser.showSaveDialog(null);
            if (userSelection != JFileChooser.APPROVE_OPTION) {
                JOptionPane.showMessageDialog(null, "Operação cancelada pelo usuário.");
                return;
            }
            String caminhoArquivo = fileChooser.getSelectedFile().getAbsolutePath();

            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(caminhoArquivo));
            writer.setPageEvent(new FooterPageEvent());
            document.open();

            // ------------------- LOGO CIRCULAR PEQUENA -------------------
            InputStream logoStream = getClass().getResourceAsStream("/icons/logo.png");
            if (logoStream != null) {
                BufferedImage original = ImageIO.read(logoStream);
                int size = Math.min(original.getWidth(), original.getHeight());
                BufferedImage avatar = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2 = avatar.createGraphics();
                g2.setClip(new Ellipse2D.Float(0, 0, size, size));
                g2.drawImage(original, 0, 0, null);
                g2.dispose();
                Image logo = Image.getInstance(avatar, null);
                logo.scaleToFit(60, 60); 
                logo.setAlignment(Element.ALIGN_CENTER);
                document.add(logo);
            }

            document.add(Chunk.NEWLINE);

            // ------------------- CABEÇALHO -------------------
            Paragraph cabecalho = new Paragraph(
                    "GV System - NetCuSoft \n"
                    + "Email: leoneljacinto199@gmail.com | Telefone: 841840350",
                    new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL, BaseColor.DARK_GRAY)
            );
            cabecalho.setAlignment(Element.ALIGN_CENTER);
            cabecalho.setSpacingAfter(5);
            document.add(cabecalho);

            // Linha separadora
            LineSeparator ls = new LineSeparator();
            document.add(new Chunk(ls));

            // ------------------- TÍTULO -------------------
            Paragraph titulo = new Paragraph("Relatório de Usuários",
                    new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.BLACK));
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingBefore(5);
            titulo.setSpacingAfter(10);
            document.add(titulo);

            // ------------------- DATA DE EMISSÃO -------------------
            String dataFormatada = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
            Paragraph data = new Paragraph("Data de emissão: " + dataFormatada,
                    new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.NORMAL, BaseColor.DARK_GRAY));
            data.setAlignment(Element.ALIGN_RIGHT);
            data.setSpacingAfter(5);
            document.add(data);

            // ------------------- TABELA -------------------
            PdfPTable tabela = new PdfPTable(5);
            tabela.setWidthPercentage(100);
            tabela.setSpacingBefore(5);
            tabela.setWidths(new float[]{1f, 3f, 4f, 2f, 2f});

            Font fontCabecalho = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.WHITE);
            String[] colunas = {"ID", "Nome", "Email", "Perfil", "Estado"};
            for (String coluna : colunas) {
                PdfPCell celula = new PdfPCell(new Phrase(coluna, fontCabecalho));
                celula.setBackgroundColor(new BaseColor(0,51,102)); 
                celula.setHorizontalAlignment(Element.ALIGN_CENTER);
                celula.setPadding(4);
                tabela.addCell(celula);
            }

            Font fontLinha = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.NORMAL, BaseColor.BLACK);
            boolean corFundoLinha = false;
            for (Usuario u : usuarios) {
                BaseColor bg = corFundoLinha ? new BaseColor(255,255,255) : BaseColor.WHITE;
                tabela.addCell(new PdfPCell(new Phrase(u.getId().toString(), fontLinha)) {
                    {
                        setBackgroundColor(bg);
                    }
                });
                tabela.addCell(new PdfPCell(new Phrase(u.getNome(), fontLinha)) {
                    {
                        setBackgroundColor(bg);
                    }
                });
                tabela.addCell(new PdfPCell(new Phrase(u.getEmail(), fontLinha)) {
                    {
                        setBackgroundColor(bg);
                    }
                });
                tabela.addCell(new PdfPCell(new Phrase(u.getPerfil(), fontLinha)) {
                    {
                        setBackgroundColor(bg);
                    }
                });
                tabela.addCell(new PdfPCell(new Phrase(u.getEstado() ? "Ativo" : "Inativo", fontLinha)) {
                    {
                        setBackgroundColor(bg);
                    }
                });
                corFundoLinha = !corFundoLinha;
            }
            document.add(tabela);

            // ------------------- RODAPÉ INFORMATIVO -------------------
            Paragraph rodape = new Paragraph(
                    "Documento gerado por: " + nomeUsuarioLogado + " (" + emailUsuarioLogado + ") | © "
                    + new SimpleDateFormat("yyyy").format(new Date()) + " NetCuSoft. Todos os direitos reservados.",
                    new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.ITALIC, BaseColor.DARK_GRAY)
            );
            rodape.setAlignment(Element.ALIGN_CENTER);
            rodape.setSpacingBefore(10);
            document.add(rodape);

            document.close();
            writer.close();

            JOptionPane.showMessageDialog(null, "PDF gerado com sucesso!\n" + caminhoArquivo);

            // Abrir PDF automaticamente
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(new File(caminhoArquivo));
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao gerar PDF: " + e.getMessage());
        }
    }
}
