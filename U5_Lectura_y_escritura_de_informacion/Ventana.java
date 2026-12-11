import javax.swing.*;
import java.io.File;

public class Ventana extends JFrame {

    public Ventana(){

        setSize(200,100);
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFichero = new JMenu("Fichero");
        JMenu menuColor = new JMenu("Color");
        JMenuItem menuItGuardar = new JMenuItem("Guardar");
        JMenuItem menuItAbrir = new JMenuItem("Abrir");
        JMenu menuElegirColor = new JMenu("Elegir color");
        JMenuItem menuColorFondo = new JMenuItem("Color de fondo");

        setJMenuBar(menuBar);

        menuBar.add(menuFichero);
        menuBar.add(menuColor);
        menuFichero.add(menuItAbrir);
        menuFichero.add(menuItGuardar);
        menuColor.add(menuElegirColor);
        menuElegirColor.add(menuColorFondo);


        menuItAbrir.addActionListener((ae)->JOptionPane.showMessageDialog(null,eligeFichero()));

        menuColorFondo.addActionListener((ae)->getContentPane().setBackground(JColorChooser.showDialog(new JColorChooser(), "Elige color", null)));

        setVisible(true);

    }

    public static File eligeFichero(){

        JFileChooser chooser = new JFileChooser();
        chooser.showOpenDialog(null);
        return chooser.getSelectedFile();

    }

}
