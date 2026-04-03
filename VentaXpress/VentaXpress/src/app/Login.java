package app;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controllers.UsuarioController;
import views.MenuPrincipal;

public class Login extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private UsuarioController usuarioController;

    public Login() {
        usuarioController = new UsuarioController();
        setTitle("Login");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(30, 30, 80, 30);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(100, 30, 150, 30);
        add(txtUsuario);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(30, 70, 80, 30);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(100, 70, 150, 30);
        add(txtPassword);

        btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setBounds(80, 120, 120, 30);
        add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                autenticarUsuario();
            }
        });

        setVisible(true);
    }

    private void autenticarUsuario() {
        String usuario = txtUsuario.getText();
        String password = new String(txtPassword.getPassword());

        if (usuarioController.autenticar(usuario, password)) {
            JOptionPane.showMessageDialog(this, "Bienvenido, " + usuario);
            dispose();
            new MenuPrincipal();  // Abre el menú principal después de iniciar sesión
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas. Inténtelo de nuevo.");
        }
    }
}