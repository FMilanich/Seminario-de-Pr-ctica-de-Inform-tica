package modelo;

import java.time.LocalDate;

// Representa una entrada de mercadería al stock
public class Ingreso extends Movimiento {

    private Proveedor proveedor;

    public Ingreso(int id,
                   Producto producto,
                   int cantidad,
                   LocalDate fecha,
                   Proveedor proveedor) {

        super(id, producto, cantidad, fecha);
        this.proveedor = proveedor;
    }

    // Identifica el movimiento como ingreso
    @Override
    public String getTipo() {
        return "INGRESO";
    }
}