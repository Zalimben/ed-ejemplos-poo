package poo.ejemplos.Animales;

/**
 * Clase que representa un gato.
 *
 * @author szalimben
 */
public class Gato extends Felino {

    public static final String ESPECIE = "Catus";

    public Gato() {
        super("Michi", ESPECIE, "Whiskas", 0);
    }

    public Gato(String nombre) {
        super(nombre, ESPECIE, "Whiskas", 0);
    }

    public String getNombre() {
        return this.nombre;
    }

    @Override
    public void emitirSonido() {
        System.out.println("Miau!");
    }

    @Override
    public void moverse() {
        correr();
    }
}
