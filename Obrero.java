// Subclase Obrero
public class Obrero extends Empleado {

    public Obrero(String nombre, String cedula, double sueldoBase) {
        super(nombre, cedula, sueldoBase);
    }

    // 0% de bonificación
    @Override
    public double calcularSueldo() {
        return sueldoBase;
    }

    @Override
    public String obtenerDetalles() {

        return String.format(
                "%-4d | %-12s | %-10s | %-10s | $%-10.2f | $%-10.2f",
                id,
                nombre,
                cedula,
                "Obrero",
                sueldoBase,
                calcularSueldo()
        );
    }
}