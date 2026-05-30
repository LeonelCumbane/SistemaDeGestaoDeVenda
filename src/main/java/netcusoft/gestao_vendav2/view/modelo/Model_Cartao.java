/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netcusoft.gestao_vendav2.view.modelo;

import javax.swing.Icon;

/**
 *
 * @author leonel
 */
public class Model_Cartao {

    private Icon icon;
    private String titulo;
    private String valores;
    private String descricao;

    public Icon getIcon() {
        return icon;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getValores() {
        return valores;
    }

    public void setValores(String valores) {
        this.valores = valores;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Model_Cartao() {
    }

    public Model_Cartao(Icon icon, String titulo, String valores, String descricao) {
        this.icon = icon;
        this.titulo = titulo;
        this.valores = valores;
        this.descricao = descricao;
    }
    

}
