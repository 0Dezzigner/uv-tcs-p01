package com.uv.ventas.modelo;

import com.uv.ventas.excepciones.VentaException;

public final class Monto {
    private final double valor;

    public Monto(double valor) {
        if (valor < 0) {
            throw new VentaException("Error: Monto invalido por ser menor a cero");
        }
        this.valor = valor;
    }

    public double getValor() { return valor; }

    public Monto sumar(Monto otro) {
        if (otro == null) throw new VentaException("No se puede sumar un monto nulo");
        return new Monto(this.valor + otro.valor);
    }

    public Monto multiplicar(int cantidad) {
        if (cantidad < 0) throw new VentaException("No se puede multiplicar por negativo");
        return new Monto(this.valor * cantidad);
    }
}