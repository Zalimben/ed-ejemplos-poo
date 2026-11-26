package poo.ejemplos.Animales;

import poo.ejemplos.Animales.interfaces.Corredor;
import poo.ejemplos.Animales.interfaces.Nadador;
import poo.ejemplos.Animales.interfaces.Volador;

public class Pato
    extends Animal
    implements Volador, Nadador, Corredor {

    public Pato(String nombre, int edad) {
        super(nombre, "", edad);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Cuac Cuac");
    }

    @Override
    public void moverse() {
        volar();
    }

    @Override
    public void volar() {
        System.out.println(nombre + " está volando.");
    }

    @Override
    public void nadar() {
        System.out.println(nombre + " está nadando.");
    }

    @Override
    public void correr() {
        System.out.println(nombre + " está caminando.");
    }

}
