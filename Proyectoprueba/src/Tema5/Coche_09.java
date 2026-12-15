package Tema5;

import java.util.Objects;
import java.util.Scanner;

public class Coche_09 {
	private String matricula;
	private int puerta;
	private String modelo;
	
	public static void main (String[] args) {
		Coche_09(matricula, puerta, matricula);
	}
		public Coche_09(String matricula, int puerta,String modelo) {
		Scanner mat = new Scanner(System.in);
		System.out.println("Matricula: ");
		
		Scanner pue = new Scanner(System.in);
		System.out.println("Puerta: ");
		
		Scanner mod = new Scanner(System.in);
		System.out.println("Modelo: ");
		
		matricula = mat.next();
		puerta = pue.nextInt();
		modelo = mod.next();
		System.out.println(matricula+puerta+modelo);
	}
	public void CocheVacio() {
		
	}
	
	
	
	
	/*
		try {
			// Prueba aqui
		} catch (Exception e) {
			e.printStackTrace();
		}
	*/
}
