package com.uv.ventas.modelo;

import com.uv.ventas.excepciones.ProductoException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    public void testCreacionValida() {
        Producto p = new Producto("P001", "Laptop", 15000.0, 10);
        assertEquals("P001", p.getCodigo());
        assertEquals("Laptop", p.getNombre());
        assertEquals(15000.0, p.getPrecio());
        assertEquals(10, p.getExistencia());
    }

    @Test
    public void testRechazoDatosInvalidos() {
        try {
            new Producto("P002", "Mouse", -250.0, 5);
            fail("Se esperaba que lanzara ProductoException por el precio negativo");
        } catch (ProductoException exPrecio) {
            assertEquals("El precio debe ser mayor a 0", exPrecio.getMessage());
        }

        try {
            new Producto("P003", "Teclado", 500.0, -2);
            fail("Se esperaba que lanzara ProductoException por la existencia negativa");
        } catch (ProductoException exExistencia) {
            assertEquals("La existencia no puede ser negativa", exExistencia.getMessage());
        }
    }
}