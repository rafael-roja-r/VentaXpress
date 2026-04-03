package views;

import javax.swing.*;
import controllers.ReporteController;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reportes extends JFrame {
    private JButton btnReporteVentas, btnReporteProductos;
    private JTextArea textAreaReportes;
    private ReporteController reporteController;

    public Reportes() {
        reporteController = new ReporteController();
        setTitle("Generar Reportes");
        setSize(500, 400);
        
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Reportes del Sistema");
        lblTitulo.setBounds(180, 20, 200, 30);
        add(lblTitulo);

        btnReporteVentas = new JButton("Reporte de Ventas");
        btnReporteVentas.setBounds(50, 70, 150, 30);
        add(btnReporteVentas);

        btnReporteProductos = new JButton("Reporte de Productos");
        btnReporteProductos.setBounds(250, 70, 180, 30);
        add(btnReporteProductos);

        textAreaReportes = new JTextArea();
        textAreaReportes.setBounds(50, 120, 380, 200);
        add(textAreaReportes);

        btnReporteVentas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generarReporteVentas();
            }
        });

        btnReporteProductos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generarReporteProductos();
            }
        });

        setVisible(true);
    }

    private void generarReporteVentas() {
        String reporteVentas = reporteController.generarReporteVentas();
        textAreaReportes.setText(reporteVentas);
    }

    private void generarReporteProductos() {
        String reporteProductos = reporteController.generarReporteProductos();
        textAreaReportes.setText(reporteProductos);
    }
}