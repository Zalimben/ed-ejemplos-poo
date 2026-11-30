package poo.ejemplos.Animales;

import poo.ejemplos.Animales.interfaces.Corredor;

public class Canino extends Animal implements Corredor {

    public static final String GENERO = "Canis";

    public Canino(String nombre, String alimento, int edad) {
        super(nombre, GENERO, alimento, edad);
    }

    public Canino(String nombre, String subgenero, String alimento, int edad) {
        super(nombre, GENERO.concat(" ").concat(subgenero), alimento, edad);
    }

    @Override
    public void emitirSonido() {
        System.out.println(nombre + " está emitiendo un sonido.");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " está moviéndose.");
    }

    @Override
    public void correr() {
        System.out.println(nombre + " está corriendo.");
    }
}
