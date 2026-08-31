package com.uv.ventas.modelo;

import com.uv.ventas.excepciones.VentaException;

public class DetalleVenta {
    private final Producto producto;
    private final int cantidad;
    private final Monto subtotal;

    public DetalleVenta(Producto producto, int cantidad) {
        if (producto == null) {
            throw new VentaException("El producto es obligatorio");
        }
        if (cantidad <= 0) {
            throw new VentaException("La cantidad debe ser mayor a 0");
        }
        if (cantidad > producto.getExistencia()) {
            throw new VentaException("Existencia insuficiente para el producto: " + producto.getNombre());
        }

        this.producto = producto;
        this.cantidad = cantidad;
        
        // El subtotal se calcula automáticamente (Invariante)
        Monto precio = new Monto(producto.getPrecio());
        this.subtotal = precio.multiplicar(cantidad);
        
        // Descontar inventario en memoria
        this.producto.setExistencia(this.producto.getExistencia() - cantidad);
    }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public Monto getSubtotal() { return subtotal; }
}