package poo.ejemplos.Animales;

import poo.ejemplos.Animales.interfaces.Corredor;

/**
 * Clase que representa un perro. Extiende la clase abstracta Animal
 *
 * @author szalimben
 */
public class Perro extends Canino implements Corredor {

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
        super.emitirSonido();
    }

    @Override
    public void moverse() {
        correr();
    }

    @Override
    public void correr() {
        System.out.println(nombre + " está corriendo.");
    }
}
