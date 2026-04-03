package views;

import javax.swing.*;
import controllers.ProductoController;
import models.Producto;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MantenimientoProductos extends JFrame {
    private JTextField txtCodigo, txtNombre, txtPrecio, txtStockActual, txtStockMinimo, txtStockMaximo;
    private JButton btnAgregar, btnModificar, btnEliminar, btnBuscar;
    private ProductoController productoController;

    public MantenimientoProductos() {
        productoController = new ProductoController();
        setTitle("Mantenimiento de Productos");
        setSize(400, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(30, 30, 100, 30);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(150, 30, 200, 30);
        add(txtCodigo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 70, 100, 30);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 70, 200, 30);
        add(txtNombre);

        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setBounds(30, 110, 100, 30);
        add(lblPrecio);
        
        txtPrecio = new JTextField();
        txtPrecio.setBounds(150, 110, 200, 30);
        add(txtPrecio);

        JLabel lblStockActual = new JLabel("Stock Actual:");
        lblStockActual.setBounds(30, 150, 100, 30);
        add(lblStockActual);

        txtStockActual = new JTextField();
        txtStockActual.setBounds(150, 150, 200, 30);
        add(txtStockActual);

        JLabel lblStockMinimo = new JLabel("Stock Mínimo:");
        lblStockMinimo.setBounds(30, 190, 100, 30);
        add(lblStockMinimo);

        txtStockMinimo = new JTextField();
        txtStockMinimo.setBounds(150, 190, 200, 30);
        add(txtStockMinimo);

        JLabel lblStockMaximo = new JLabel("Stock Máximo:");
        lblStockMaximo.setBounds(30, 230, 100, 30);
        add(lblStockMaximo);

        txtStockMaximo = new JTextField();
        txtStockMaximo.setBounds(150, 230, 200, 30);
        add(txtStockMaximo);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(30, 280, 100, 30);
        add(btnAgregar);

        btnModificar = new JButton("Modificar");
        btnModificar.setBounds(140, 280, 100, 30);
        add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(250, 280, 100, 30);
        add(btnEliminar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(250, 30, 100, 30);
        add(btnBuscar);

        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarProducto();
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modificarProducto();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminarProducto();
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarProducto();
            }
        });

        setVisible(true);
    }

    private void agregarProducto() {
        int codigo = Integer.parseInt(txtCodigo.getText());
        String nombre = txtNombre.getText();
        double precio = Double.parseDouble(txtPrecio.getText());
        int stockActual = Integer.parseInt(txtStockActual.getText());
        int stockMinimo = Integer.parseInt(txtStockMinimo.getText());
        int stockMaximo = Integer.parseInt(txtStockMaximo.getText());

        Producto producto = new Producto(codigo, nombre, precio, stockActual, stockMinimo, stockMaximo);
        productoController.agregarProducto(producto);
        JOptionPane.showMessageDialog(this, "Producto agregado correctamente.");
    }

    private void modificarProducto() {
        int codigo = Integer.parseInt(txtCodigo.getText());
        String nombre = txtNombre.getText();
        double precio = Double.parseDouble(txtPrecio.getText());
        int stockActual = Integer.parseInt(txtStockActual.getText());
        int stockMinimo = Integer.parseInt(txtStockMinimo.getText());
        int stockMaximo = Integer.parseInt(txtStockMaximo.getText());

        Producto producto = new Producto(codigo, nombre, precio, stockActual, stockMinimo, stockMaximo);
        productoController.modificarProducto(producto);
        JOptionPane.showMessageDialog(this, "Producto modificado correctamente.");
    }

    private void eliminarProducto() {
        int codigo = Integer.parseInt(txtCodigo.getText());
        productoController.eliminarProducto(codigo);
        JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");
    }

    private void buscarProducto() {
        int codigo = Integer.parseInt(txtCodigo.getText());
        Producto producto = productoController.buscarProducto(codigo);
        if (producto != null) {
            txtNombre.setText(producto.getNombre());
            txtPrecio.setText(String.valueOf(producto.getPrecio()));
            txtStockActual.setText(String.valueOf(producto.getStockActual()));
            txtStockMinimo.setText(String.valueOf(producto.getStockMinimo()));
            txtStockMaximo.setText(String.valueOf(producto.getStockMaximo()));
        } else {
            JOptionPane.showMessageDialog(this, "Producto no encontrado.");
        }
    }
}
