package com.uv.ventas.modelo;

import com.uv.ventas.excepciones.VentaException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Venta {
    private final List<DetalleVenta> detalles;
    private Monto total;

    public Venta() {
        this.detalles = new ArrayList<>();
        this.total = new Monto(0);
    }

    public void agregarDetalle(DetalleVenta detalle) {
        if (detalle == null) {
            throw new VentaException("El detalle no puede ser nulo");
        }
        this.detalles.add(detalle);
        // El total se actualiza automáticamente (Invariante)
        this.total = this.total.sumar(detalle.getSubtotal());
    }

    public List<DetalleVenta> getDetalles() {
        return Collections.unmodifiableList(detalles); // Proteger la lista
    }

    public Monto getTotal() { return total; }
}