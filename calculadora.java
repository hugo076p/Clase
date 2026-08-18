public class calculadora {

    // Método para sumar dos enteros
    public int sumar(int a, int b) {
        return a + b;
    }

    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    // Método para sumar dos números de punto flotante
    public double sumar(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        calculadora calculadora = new calculadora();

        System.out.println("Suma de enteros: " + calculadora.sumar(5, 10));
        System.out.println("Suma de tres enterogit s: " + calculadora.sumar(5, 10, 15));
        System.out.println("Suma de números de punto flotante: " + calculadora.sumar(3.5, 2.8));
    }
}