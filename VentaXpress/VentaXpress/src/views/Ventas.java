package views;

import javax.swing.*;
import controllers.VentaController;
import models.Producto;
import models.Venta;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventas extends JFrame {
    private JTextField txtCodigoProducto, txtCantidad, txtTotal;
    private JButton btnAgregar, btnFinalizarVenta;
    private VentaController ventaController;

    public Ventas() {
        ventaController = new VentaController();
        setTitle("Ventas");
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblCodigoProducto = new JLabel("Código de Producto:");
        lblCodigoProducto.setBounds(30, 30, 150, 30);
        add(lblCodigoProducto);

        txtCodigoProducto = new JTextField();
        txtCodigoProducto.setBounds(180, 30, 150, 30);
        add(txtCodigoProducto);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(30, 70, 100, 30);
        add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(180, 70, 150, 30);
        add(txtCantidad);

        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setBounds(30, 110, 100, 30);
        add(lblTotal);

        txtTotal = new JTextField();
        txtTotal.setBounds(180, 110, 150, 30);
        add(txtTotal);

        btnAgregar = new JButton("Agregar al Carrito");
        btnAgregar.setBounds(30, 160, 150, 30);
        add(btnAgregar);

        btnFinalizarVenta = new JButton("Finalizar Venta");
        btnFinalizarVenta.setBounds(200, 160, 150, 30);
        add(btnFinalizarVenta);

        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarProductoVenta();
            }
        });

        btnFinalizarVenta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                finalizarVenta();
            }
        });

        setVisible(true);
    }

    private void agregarProductoVenta() {
        int codigoProducto = Integer.parseInt(txtCodigoProducto.getText());
        int cantidad = Integer.parseInt(txtCantidad.getText());
        Producto producto = ventaController.buscarProducto(codigoProducto);
        
        if (producto != null) {
            double total = ventaController.calcularTotal(producto, cantidad);
            txtTotal.setText(String.valueOf(total));
            JOptionPane.showMessageDialog(this, "Producto agregado al carrito.");
        } else {
            JOptionPane.showMessageDialog(this, "Producto no encontrado.");
        }
    }

    private void finalizarVenta() {
        double total = Double.parseDouble(txtTotal.getText());
        Venta venta = new Venta(total);
        ventaController.finalizarVenta(venta);
        JOptionPane.showMessageDialog(this, "Venta finalizada. Total: " + total);
    }
}