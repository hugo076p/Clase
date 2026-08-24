// Clase abstracta
abstract class Animal {
    public abstract void hacerSonido();
    public abstract void moverse();
}

// Subclases
class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro ladra: ¡Guau!");
    }

    @Override
    public void moverse() {
        System.out.println("El perro corre alegremente.");
    }
}

class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El gato maulla: Miau!");
    }

    @Override
    public void moverse() {
        System.out.println("El gato camina sigilosamente.");
    }
}

class Pajaro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El pajaro canta: PioOO!");
    }

    @Override
    public void moverse() {
        System.out.println("El pajaro vuela por el cielo.");
    }
}

class Serpiente extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("La serpiente sisea: Sss");
    }

    @Override
    public void moverse() {
        System.out.println("La serpiente se desliza por el suelo.");
    }
}

// Clase principal
public class SistemaAnimales {
    public static void main(String[] args) {
        Animal[] animales = { new Perro(), new Gato(),
         new Pajaro(), new Serpiente() };

        for (Animal a : animales) {
            a.hacerSonido();
            a.moverse();
            System.out.println("-------------------");
        }
    }
}
