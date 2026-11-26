
package poo.ejemplos.Personales.usoInterfaces;

import java.util.Date;
import poo.ejemplos.Personales.interfaces.Caminante;
import poo.ejemplos.Personales.interfaces.Trabajador;

/**
 * Adaptación de la clase de ejemplo POO publicada por el Prof. Claudio Barua en
 * el aula virtual de Est. de Datos, FP-UNA
 * 
 * @author dezeta
 *
 */
public class Jefe extends Empleado implements Trabajador, Caminante {
	public static final int SOBRE_SUELDO = SALARIO_MINIMO;

	public Jefe() {
		super();
	}

	public Jefe(int ced, String nom, String ape, byte edad, int sueldo) {
		super(ced, nom, ape, edad, sueldo);
	}

	@Override
	public int calcularSalario() {
		return (int) ((sueldo + SOBRE_SUELDO) * 0.75);
	}

	@Override
	public String toString() {
		return "Jefe{" + super.toString() + '}';
	}

	@Override
	public Date marcarEntrada() {
		return null;
	}

	@Override
	public Date marcarSalida() {
		return null;
	}

	@Override
	public void trabajar() {

	}

	@Override
	public int cobrarSalario() {
		return 0;
	}

	@Override
	public void caminar(int pasos) {

	}

	@Override
	public void trotar(float km) {

	}

	@Override
	public void correr(float km) {

	}
}
