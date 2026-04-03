package views;

import javax.swing.*;
import controllers.AlmacenController;
import models.Producto;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Almacen extends JFrame {
    private JTextField txtCodigoProducto, txtStockActual;
    private JButton btnBuscar, btnActualizarStock;
    private AlmacenController almacenController;

    public Almacen() {
        almacenController = new AlmacenController();
        setTitle("Almacén");
        setSize(400, 200);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblCodigoProducto = new JLabel("Código de Producto:");
        lblCodigoProducto.setBounds(30, 30, 150, 30);
        add(lblCodigoProducto);

        txtCodigoProducto = new JTextField();
        txtCodigoProducto.setBounds(180, 30, 150, 30);
        add(txtCodigoProducto);

        JLabel lblStockActual = new JLabel("Stock Actual:");
        lblStockActual.setBounds(30, 70, 150, 30);
        add(lblStockActual);

        txtStockActual = new JTextField();
        txtStockActual.setBounds(180, 70, 150, 30);
        add(txtStockActual);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(30, 120, 100, 30);
        add(btnBuscar);

        btnActualizarStock = new JButton("Actualizar Stock");
        btnActualizarStock.setBounds(150, 120, 150, 30);
        add(btnActualizarStock);

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarProducto();
            }
        });

        btnActualizarStock.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actualizarStock();
            }
        });

        setVisible(true