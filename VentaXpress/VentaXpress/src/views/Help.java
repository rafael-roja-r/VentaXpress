package views;

import javax.swing.*;

public class Help extends JFrame {
    public Help() {
        setTitle("Ayuda del Sistema");
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Ayuda del Sistema de Ventas");
        lblTitulo.setBounds(80, 30, 250, 30);
        add(lblTitulo);

        JTextArea textAreaAyuda = new JTextArea();
        textAreaAyuda.setBounds(50, 80, 300, 150);
        textAreaAyuda.setText("Instrucciones:\n\n"
                + "1. Para gestionar productos, vaya a Mantenimiento > Productos.\n"
                + "2. Para realizar una venta, vaya a Ventas > Nueva Venta.\n"
                + "3. Para gestionar el stock, vaya a Almacén > Stock.\n"
                + "4. Para generar reportes, vaya a Reportes.\n"
                + "5. En caso de problemas, contacte al administrador del sistema.");
        textAreaAyuda.setEditable(false);
        add(textAreaAyuda);

        setVisible(true);
    }
}
