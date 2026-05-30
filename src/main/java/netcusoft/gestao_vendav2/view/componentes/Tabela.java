/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netcusoft.gestao_vendav2.view.componentes;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author leonel
 */
public class Tabela extends JTable {

    public Tabela() {
    setShowVerticalLines(true);
        setRowHeight(30);
        setGridColor(new Color(230,230,230));
        getTableHeader().setReorderingAllowed(false);
        getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer(){
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        TabelaCabecalho tc=new TabelaCabecalho(value+ "");
        return tc;
        
        }
                });
        setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component component=super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
           
            if(isSelected){
                component.setForeground(new Color(13,135,182));
            } else{
                component.setForeground(new Color(102,102,102));
            }
            component.setBackground(Color.WHITE);
            return  component;
        }
        
        });
    }

    
    

}
