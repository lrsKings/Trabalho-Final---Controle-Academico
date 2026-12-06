/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package visao;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

/**
 *
 * @author W1021H2
 */
public class Estilo {
    public static final Color FUNDO = new Color(105, 116, 128);
    public static final Color AZUL = new Color(19, 31, 59);

    public static void aplicar(JInternalFrame tela) {
        tela.getContentPane().setBackground(FUNDO);
        pintar(tela.getContentPane());
    }

    //percorre todos os componentes da tela e aplica as cores
    private static void pintar(Container container) {
        for (Component c : container.getComponents()) {
            if (c instanceof JLabel) {
                c.setForeground(AZUL);
            } else if (c instanceof JButton) {
                JButton b = (JButton) c;
                b.setBackground(AZUL);
                b.setForeground(Color.WHITE);
                b.setFocusPainted(false);
                b.setOpaque(true);
                b.setContentAreaFilled(false);
            } else if (c instanceof JTextField) {
                ((JTextField) c).setBorder(new LineBorder(AZUL, 1, true));
            } else if (c instanceof JComboBox || c instanceof JList) {
                c.setBackground(Color.WHITE);
            }
            if (c instanceof Container) {
                pintar((Container) c);
            }
        }
    }
}