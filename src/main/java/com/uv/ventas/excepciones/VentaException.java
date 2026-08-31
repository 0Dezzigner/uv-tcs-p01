package com.uv.ventas.excepciones;

public class VentaException extends RuntimeException {
    public VentaException(String mensaje) {
        super(mensaje);
    }
}