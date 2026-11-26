package poo.ejemplos.Figuras;

public class Fractal extends Figura {

    private final int nivel;

    public Fractal(int nivel) {
        this.forma = "Fractal";
        this.nivel = nivel;
    }

    @Override
    public float calcularArea() {
        return (float) Math.pow(3, nivel);
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando un Fractal de nivel " + this.nivel);
    }

    @Override
    public float calcularPerimetro() {
        return (float) Math.pow(4, nivel);
    }


}
