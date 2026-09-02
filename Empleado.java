import java.util.ArrayList;
import java.util.List;

// Clase abstracta Empleado
public abstract class Empleado {

    // Atributos estáticos
    protected static int totalEmpleados = 0;
    protected static int proximoId = 1;

    // Registro global de empleados
    private static List<Empleado> registroEmpleados = new ArrayList<>();

    // Atributos de instancia
    protected int id;
    protected String nombre;
    protected String cedula;
    protected double sueldoBase;

    public Empleado(String nombre, String cedula, double sueldoBase) {

        this.id = proximoId++;
        this.nombre = nombre;
        this.cedula = cedula;
        this.sueldoBase = sueldoBase;

        totalEmpleados++;

        // Registrar automáticamente la instancia
        registroEmpleados.add(this);
    }

    // Método static
    public static int obtenerTotalEmpleados() {
        return totalEmpleados;
    }

    // Método static
    public static void mostrarEstadisticas() {

        double totalNomina = 0;

        for (Empleado emp : registroEmpleados) {
            totalNomina += emp.calcularSueldo();
        }

        double sueldoPromedio = 0;

        if (totalEmpleados > 0) {
            sueldoPromedio = totalNomina / totalEmpleados;
        }

        System.out.println("\n=== ESTADISTICAS GLOBALES ===");
        System.out.println(
                "Total de empleados registrados: "
                + totalEmpleados
        );

        System.out.printf(
                "Costo total de la nomina: $%.2f%n",
                totalNomina
        );

        System.out.printf(
                "Sueldo promedio: $%.2f%n",
                sueldoPromedio
        );
    }

    // Métodos abstractos
    public abstract double calcularSueldo();

    public abstract String obtenerDetalles();
}