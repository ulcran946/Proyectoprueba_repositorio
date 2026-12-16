package Tema5;

import java.util.Objects;
import java.util.Scanner;

public class Coche_08 {

	static Scanner sc = new Scanner(System.in);
	private String matricula;
	private int puerta;
	private String modelo;
	
	
	protected Coche_08() {}
	
	protected Coche_08(String matricula) {
		setMatricula(matricula);
	}
	
	protected Coche_08(String matricula, int puerta, String modelo) {
		setMatricula(matricula);
		setPuerta(puerta);
		setModelo(modelo);
	}
	
	// Get
	public String getMatricula() {
		return matricula;
	}
	public int getPuerta() {
		return puerta;
	}
	public String getModelo() {
		return modelo;
	}
	// Set
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	
	public void setPuerta(int puerta) {
		this.puerta = puerta;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	static void MostrarArrayCoches(Coche_08[] array) {
		System.out.println("--------------------------------------------------");
		for (Coche_08 coche : array) {
			System.out.println(coche + " ");
		}System.out.println("--------------------------------------------------");
	}
	static Coche_08 rellenar () {
		System.out.print("Introduce el número de matrícula del coche: ");
			String matricula = sc.nextLine();
		System.out.print("Introduce el número de puertas ");
			int puertas = sc.nextInt();
			// Limpiar Scanner
			sc.nextLine();
		System.out.print("Introduce el Modelo del coche: ");
			String modelo = sc.nextLine();
			Coche_08 coche = new Coche_08(matricula, puertas, modelo);
		return coche;
	}
	public static void main(String[] args) {
		
		/*Se crean los coches*/
		Coche_08 C1 = rellenar();
		Coche_08 C2 = rellenar();
		Coche_08 C3 = rellenar();
		/* Mostrarlos por pantalla*/
		System.out.println(C1);
		System.out.println(C2);
		System.out.println(C3);
		/* Array estático de coche */
		Coche_08[] ArrayDeCoches = {C1, C2, C3};
		MostrarArrayCoches(ArrayDeCoches);
		/* Comprobar 2 coches iguales */
		System.out.println(C1.equals(C2));
		System.out.println(C2.equals(C3));
		System.out.println(C3.equals(C1));
	}

	public int hashCode() {
		return Objects.hash(matricula);
	}

	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Coche_08 other = (Coche_08) obj;
		return Objects.equals(matricula, other.matricula);
	}


	public String toString() {
		return "Coche_08 [matricula=" + matricula + ", puerta=" + puerta + ", modelo=" + modelo + "]";
	}
}
