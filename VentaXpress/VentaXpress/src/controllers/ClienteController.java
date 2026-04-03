package controllers;

import models.Cliente;
import java.util.ArrayList;

public class ClienteController {
    private ArrayList<Cliente> listaClientes;

    public ClienteController() {
        listaClientes = new ArrayList<>();
    }

    public void agregarCliente(Cliente cliente) {
        listaClientes.add(cliente);
    }

    public Cliente buscarCliente(int codigoCliente) {
        for (Cliente c : listaClientes) {
            if (c.getCodigoCliente() == codigoCliente) {
                return c;
            }
        }
        return null;
    }

    public void modificarCliente(Cliente cliente) {
        Cliente clienteExistente = buscarCliente(cliente.getCodigoCliente());
        if (clienteExistente != null) {
            clienteExistente.setNombres(cliente.getNombres());
            clienteExistente.setApellidos(cliente.getApellidos());
            clienteExistente.setDireccion(cliente.getDireccion());
            clienteExistente.setTelefono(cliente.getTelefono());
            clienteExistente.setDni(cliente.getDni());
        }
    }

    public void eliminarCliente(int codigoCliente) {
        listaClientes.removeIf(cliente -> cliente.getCodigoCliente() == codigoCliente);
    }

    public ArrayList<Cliente> listarClientes() {
        return listaClientes;
    }
}