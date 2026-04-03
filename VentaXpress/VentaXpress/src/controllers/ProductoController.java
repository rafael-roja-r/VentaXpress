package controllers;

import models.Producto;
import java.util.ArrayList;

public class ProductoController {
    private ArrayList<Producto> listaProductos;

    public ProductoController() {
        listaProductos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);
    }

    public Producto buscarProducto(int codigoProducto) {
        for (Producto p : listaProductos) {
            if (p.getCodigoProducto() == codigoProducto) {
                return p;
            }
        }
        return null;
    }

    public void modificarProducto(Producto producto) {
        Producto productoExistente = buscarProducto(producto.getCodigoProducto());
        if (productoExistente != null) {
            productoExistente.setNombre(producto.getNombre());
            productoExistente.setPrecio(producto.getPrecio());
            productoExistente.setStockActual(producto.getStockActual());
            productoExistente.setStockMinimo(producto.getStockMinimo());
            productoExistente.setStockMaximo(producto.getStockMaximo());
        }
    }

    public void eliminarProducto(int codigoProducto) {
        listaProductos.removeIf(producto -> producto.getCodigoProducto() == codigoProducto);
    }

    public ArrayList<Producto> listarProductos() {
        return listaProductos;
    }
}