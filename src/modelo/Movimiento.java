package modelo;

import java.time.LocalDate;

// Clase abstracta que modela un movimiento de stock
public abstract class Movimiento {

    protected int id;
    protected Producto producto;
    protected int cantidad;
    protected LocalDate fecha;

    public Movimiento(int id,
                      Producto producto,
                      int cantidad,
                      LocalDate fecha) {

        this.id = id;
        this.producto = producto;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    // Devuelve el tipo concreto de movimiento
    public abstract String getTipo();
}