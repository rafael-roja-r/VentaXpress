package views;

import javax.swing.*;
import controllers.ClienteController;
import models.Cliente;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MantenimientoClientes extends JFrame {
    private JTextField txtCodigo, txtNombres, txtApellidos, txtDireccion, txtTelefono, txtDni;
    private JButton btnAgregar, btnModificar, btnEliminar, btnBuscar;
    private ClienteController clienteController;

    public MantenimientoClientes() {
        clienteController = new ClienteController();
        setTitle("Mantenimiento de Clientes");
        setSize(400, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(30, 30, 100, 30);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(150, 30, 200, 30);
        add(txtCodigo);

        JLabel lblNombres = new JLabel("Nombres:");
        lblNombres.setBounds(30, 70, 100, 30);
        add(lblNombres);

        txtNombres = new JTextField();
        txtNombres.setBounds(150, 70, 200, 30);
        add(txtNombres);

        JLabel lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setBounds(30, 110, 100, 30);
        add(lblApellidos);

        txtApellidos = new JTextField();
        txtApellidos.setBounds(150, 110, 200, 30);
        add(txtApellidos);

        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setBounds(30, 150, 100, 30);
        add(lblDireccion);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(150, 150, 200, 30);
        add(txtDireccion);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(30, 190, 100, 30);
        add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(150, 190, 200, 30);
        add(txtTelefono);

        JLabel lblDni = new JLabel("DNI:");
        lblDni.setBounds(30, 230, 100, 30);
        add(lblDni);

        txtDni = new JTextField();
        txtDni.setBounds(150, 230, 200, 30);
        add(txtDni);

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
                agregarCliente();
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modificarCliente();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminarCliente();
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarCliente();
            }
        });

        setVisible(true);
    }

    private void agregarCliente() {
        int codigo = Integer.parseInt(txtCodigo.getText());
        String nombres = txtNombres.getText();
        String apellidos = txtApellidos.getText();
        String direccion = txtDireccion.getText();
        String telefono = txtTelefono.getText();
        String dni = txtDni.getText();
        
        Cliente cliente = new Cliente(codigo, nombres, apellidos, direccion, telefono, dni);
        clienteController.agregarCliente(cliente);
        JOptionPane.showMessageDialog(this, "Cliente agregado correctamente.");
    }

    private void modificarCliente() {
        int codigo = Integer.parseInt(txtCodigo.getText());
        String nombres = txtNombres.getText();
        String apellidos = txtApellidos.getText();
        String direccion = txtDireccion.getText();
        String telefono = txtTelefono.getText();
        String dni = txtDni.getText();

        Cliente cliente = new Cliente(codigo, nombres, apellidos, direccion, telefono, dni);
        clienteController.modificarCliente(cliente);
        JOptionPane.showMessageDialog(this, "Cliente modificado correctamente.");
    }

    private void eliminarCliente() {
        int codigo = Integer.parseInt(txtCodigo.getText());
        clienteController.eliminarCliente(codigo);
        JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente.");
    }

    private void buscarCliente() {
        int codigo = Integer.parseInt(txtCodigo.getText());
        Cliente cliente = clienteController.buscarCliente(codigo);
        if (cliente != null) {
            txtNombres.setText(cliente.getNombres());
            txtApellidos.setText(cliente.getApellidos());
            txtDireccion.setText(cliente.getDireccion());
            txtTelefono.setText(cliente.getTelefono());
            txtDni.setText(cliente.getDni());
        } else {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
        }
    }
}