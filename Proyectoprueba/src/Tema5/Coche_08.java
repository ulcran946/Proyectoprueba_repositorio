package Tema5;

import java.util.Objects;
import java.util.Scanner;

public class Coche_08 {
	private static String matricula;
	private static int puerta;
	private static String modelo;
	
	public static void main (String[] args) {
		CocheCompleto(matricula, puerta, modelo);
	}
		public static void CocheCompleto(String matricula, int puerta,String modelo) {
		Scanner mat = new Scanner(System.in);
		System.out.println("Matricula: ");
		
		Scanner pue = new Scanner(System.in);
		System.out.println("Puerta: ");
		
		Scanner mod = new Scanner(System.in);
		System.out.println("Modelo: ");
		
		matricula = mat.next();
		puerta = pue.nextInt();
		modelo = mod.next();
		System.out.println("Matricula: "+matricula+" Puerta: "+puerta+" Modelo: "+modelo);
		
		mat.close();
		pue.close();
		mod.close();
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
