package controllers;

import models.Venta;
import java.util.ArrayList;

public class VentaController {
    private ArrayList<Venta> listaVentas;

    public VentaController() {
        listaVentas = new ArrayList<>();
    }

    public void agregarVenta(Venta venta) {
        listaVentas.add(venta);
    }

    public ArrayList<Venta> listarVentas() {
        return listaVentas;
    }
}