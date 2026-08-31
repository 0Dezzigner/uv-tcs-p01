package com.uv.ventas.excepciones;

public class ProductoException extends RuntimeException{
    public ProductoException(String mensaje){
        super(mensaje);
    }
}