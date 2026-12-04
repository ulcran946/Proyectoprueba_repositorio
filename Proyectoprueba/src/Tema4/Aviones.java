package Tema4;
import java.util.Arrays;
import java.util.Scanner;
public class Aviones {
	/*
	 * Object[][]=new Object[
	 * Preguntar categoria de avion 4/5
	 * 	pasajeros=0 
	 * 	Mercancias=1
	 *Cada categoria tiene un limite 
	 * 	pasajeros (0, 100] 
	 * 	mercancias [100, 300]
	 * ]
	 * 
	 * ej:
	 * False=0|7,15,35,40
	 * True=1|100,120
	 * True=1|300
	 * 
	 * 
	 * 
	 * */
	
	 static int pedirNumero(Scanner sc,String mensaje){
         System.out.println(mensaje);
         boolean control = false;
         int categorias = 0;
         do{
        	 try{
        		 System.out.println(mensaje);
        		 categorias = sc.nextInt();
        		 control=true;
        		 }catch (Exception ex){
        			 System.out.println("Introduce un número: ");
        			 }finally{
        				 sc.nextLine();
        				 }
        	 }while(!control);      
         }


	static Object[][] cargaAvion(Scanner sc){
		System.out.println("Introduce un número de categorias: ");
		boolean control = false;
		int categorias = 0;
		do{
			try{
				categorias = sc.nextInt();
				if (categorias >0){
					control = true;
				}else{
					System.out.println("Introduce un número positivo: ");
				}

			}catch (Exception ex){
				System.out.println("Introduce un número: ");
			}finally{
				sc.nextLine();

			}
		}while(!control);
		Object[][] avion = new Object[categorias][];
		for(int i=0; i<avion.length;i++){
			Object [] ob = new Object [2];
		if((int)avion[i][1]> 0 ){
			ob[0]=1;
			}else{
				ob[1]=1;
			}
		}
		return avion;
		}
	
	public static void main (String[ ] args) {
	
		Scanner sc = new Scanner(System.in);
		Object[][] avion = cargaAvion(sc);
	} 

}
