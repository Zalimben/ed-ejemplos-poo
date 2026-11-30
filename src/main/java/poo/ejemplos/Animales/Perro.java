package poo.ejemplos.Animales;

/**
 * Clase que representa un perro.
 *
 * @author szalimben
 */
public class Perro extends Canino {

    public static final String ESPECIE = "Familiaris";

    public Perro() {
        super("Firulais", ESPECIE, "Pollito", 0);
    }

    public Perro(String nombre) {
        super(nombre, ESPECIE, "Pollito", 0);
    }

    public Perro(String nombre, String alimento) {
        super(nombre, ESPECIE, alimento, 0);
    }

    public String getNombre() {
        return this.nombre;
    }

    @Override
    public void emitirSonido() {
        System.out.println("Guau Guau");
    }

    @Override
    public void moverse() {
        correr();
    }

}
