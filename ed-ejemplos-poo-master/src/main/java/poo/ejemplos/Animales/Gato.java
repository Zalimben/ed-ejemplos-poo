package poo.ejemplos.Animales;

import poo.ejemplos.Animales.interfaces.Corredor;


public class Gato extends Felino implements Corredor {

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
    public void correr() {
        System.out.println(nombre + " está corriendo.");
    }

    @Override
    public void emitirSonido() {
        System.out.println("Miau!");
        super.emitirSonido();
    }

    @Override
    public void moverse() {
        correr();
    }
}
