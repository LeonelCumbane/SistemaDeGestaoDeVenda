package netcusoft.gestao_vendav2.view.modelo;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ModelMenu {

    private String icon;
    private String nome;
    private TipoMenu tipoMenu;

    public enum TipoMenu {
        MENU, TITULO, VAZIO;
    }
/*
    public ModelMenu(String icon, String nome, TipoMenu tipoMenu) {
        this.icon = icon;
        this.nome = nome;
        this.tipoMenu = tipoMenu;
    }
*/

    public Icon toIcon() {
        return new ImageIcon(getClass().getResource("/icons/" + icon + ".png"));
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoMenu getTipoMenu() {
        return tipoMenu;
    }

    public void setTipoMenu(TipoMenu tipoMenu) {
        this.tipoMenu = tipoMenu;
    }
}
