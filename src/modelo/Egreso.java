package modelo;

import java.time.LocalDate;

// Representa una salida de mercadería del stock
public class Egreso extends Movimiento {

    private Cliente cliente;

    public Egreso(int id,
                  Producto producto,
                  int cantidad,
                  LocalDate fecha,
                  Cliente cliente) {

        super(id, producto, cantidad, fecha);
        this.cliente = cliente;
    }

    // Identifica el movimiento como egreso
    @Override
    public String getTipo() {
        return "EGRESO";
    }
}