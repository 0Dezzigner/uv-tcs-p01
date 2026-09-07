package com.uv.ventas.modelo;

import com.uv.ventas.excepciones.VentaException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VentaTest {
    @Test
    public void testVentaExitosaYCalculoTotal() {
        Producto p1 = new Producto("P1", "Laptop", 15000.0, 10);
        Producto p2 = new Producto("P2", "Mouse", 500.0, 20);

        Venta venta = new Venta();
        venta.agregarDetalle(new DetalleVenta(p1, 1));
        venta.agregarDetalle(new DetalleVenta(p2, 2));

        assertEquals(16000.0, venta.getTotal().getValor());
        assertEquals(9, p1.getExistencia());
        assertEquals(18, p2.getExistencia());
    }

    @Test
    public void testFalloPorStockInsuficiente() {
        Producto p = new Producto("P1", "Teclado", 1000.0, 5);
        
        try {
            new DetalleVenta(p, 6);
            fail("Se lanzara VentaException por falta de stock");
        } catch (VentaException ex) {
            assertEquals("Existencia insuficiente para el producto: Teclado", ex.getMessage());
        }
    }

    @Test
    public void testFalloObjetoValorNegativo() {
        try {
            new Monto(-50.0);
            fail("Se lanzara VentaException por monto negativo");
        } catch (VentaException ex) {
            assertEquals("Error: Monto invalido por ser menor a cero", ex.getMessage());
        }
    }
}