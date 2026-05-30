/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netcusoft.gestao_vendav2.view.componentes;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JScrollBar;
import netcusoft.gestao_vendav2.view.componentes.ModernScrollBarUI;

public class BarraDeRolar extends JScrollBar{

    public BarraDeRolar() {
    
        setUI(new ModernScrollBarUI());
        setPreferredSize(new Dimension(5,5));
        setBackground(new Color(242,242,242));
        setUnitIncrement(20);
    }
    
    
}
