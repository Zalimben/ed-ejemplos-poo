package poo.ejemplos.Animales;

import poo.ejemplos.Animales.interfaces.Corredor;

public class Felino extends Animal implements Corredor {

    public static final String GENERO = "Felis";

    public Felino(String nombre) {
        super(nombre, GENERO, "Carne", 0);
    }

    public Felino(String nombre, String alimento, int edad) {
        super(nombre, GENERO, alimento, edad);
    }

    public Felino(String nombre, String especie, String alimento, int edad) {
        super(nombre, GENERO.concat(" ").concat(especie), alimento, edad);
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
