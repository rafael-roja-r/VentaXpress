package views;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPrincipal extends JFrame {
    private JButton btnClientes, btnProductos, btnVentas, btnAlmacen, btnReportes;

    public MenuPrincipal() {
        setTitle("Sistema de Ventas - Menú Principal");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        btnClientes = new JButton("Mantenimiento de Clientes");
        btnClientes.setBounds(50, 50, 300, 30);
        add(btnClientes);

        btnProductos = new JButton("Mantenimiento de Productos");
        btnProductos.setBounds(50, 90, 300, 30);
        add(btnProductos);

        btnVentas = new JButton("Ventas");
        btnVentas.setBounds(50, 130, 300, 30);
        add(btnVentas);

        btnAlmacen = new JButton("Almacén");
        btnAlmacen.setBounds(50, 170, 300, 30);
        add(btnAlmacen);

        btnReportes = new JButton("Reportes");
        btnReportes.setBounds(50, 210, 300, 30);
        add(btnReportes);

        btnClientes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new MantenimientoClientes();
            }
        });

        btnProductos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new MantenimientoProductos();
            }
        });

        btnVentas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Ventas();
            }
        });

        btnAlmacen.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Almacen();
            }
        });

        btnReportes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Reportes();
            }
        });

        setVisible(true);
    }
}