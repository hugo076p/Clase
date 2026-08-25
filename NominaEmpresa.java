// Clase principal
public class NominaEmpresa {

    public static void main(String[] args) {

        // Array polimórfico de 8 empleados
        Empleado[] nomina = new Empleado[8];

        nomina[0] = new Obrero(
                "Pedro Ruiz",
                "10111",
                1200.0
        );

        nomina[1] = new Obrero(
                "Luis Prado",
                "10112",
                1200.0
        );

        nomina[2] = new Obrero(
                "Sara Vera",
                "10113",
                1300.0
        );

        nomina[3] = new Obrero(
                "Hugo Silva",
                "10114",
                1250.0
        );

        nomina[4] = new Supervisor(
                "Marta Mora",
                "20221",
                2000.0
        );

        nomina[5] = new Supervisor(
                "David Rios",
                "20222",
                2100.0
        );

        nomina[6] = new Gerente(
                "Elena Diaz",
                "30331",
                3500.0
        );

        nomina[7] = new Gerente(
                "Andres Soto",
                "30332",
                4000.0
        );

        System.out.println(
                "============================== REPORTE DE NÓMINA =============================="
        );

        System.out.printf(
                "%-4s | %-12s | %-10s | %-10s | %-11s | %-10s%n",
                "ID",
                "Nombre",
                "Cedula",
                "Puesto",
                "S. Base",
                "S. Final"
        );

        System.out.println(
                "--------------------------------------------------------------------------------"
        );

        // Polimorfismo y ligadura dinámica
        for (Empleado emp : nomina) {
            System.out.println(emp.obtenerDetalles());
        }

        // Métodos static
        System.out.println();

        System.out.println(
                "Total de empleados: "
                + Empleado.obtenerTotalEmpleados()
        );

        Empleado.mostrarEstadisticas();
    }
}