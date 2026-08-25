// Subclase Supervisor
public class Supervisor extends Empleado {

    // 15% de bonificación
    private static final double BONIFICACION = 0.15;

    public Supervisor(String nombre, String cedula, double sueldoBase) {
        super(nombre, cedula, sueldoBase);
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase * (1.0 + BONIFICACION);
    }

    @Override
    public String obtenerDetalles() {

        return String.format(
                "%-4d | %-12s | %-10s | %-10s | $%-10.2f | $%-10.2f",
                id,
                nombre,
                cedula,
                "Supervisor",
                sueldoBase,
                calcularSueldo()
        );
    }
}