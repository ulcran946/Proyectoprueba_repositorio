package Tema5;

import Tema5.ArrayListEspecial;
import java.util.Iterator;

public class PrimerEjemploArrayList {

	public PrimerEjemploArrayList() {
	
	 
	 
	 
	 
	 
	
	}
	
	
	public static void main(String arg[]) {
		ArrayListEspecial<String> eliminar=new ArrayListEspecial<>();
		eliminar.add("alex");
		eliminar.add("david");
		eliminar.add("sergio");
		
		
		ArrayListEspecial<String> cadena=new ArrayListEspecial<>();
		 cadena.add("alex");
		 cadena.add("david");
		 cadena.add("sergio");
		 cadena.addFirst("asier");
		 cadena.add(3,"antonio");
		 cadena.add(1,"invisible");
		 cadena.add(0,"one");
		 cadena.add("one");
		 cadena.add("one");
		 
		 
		 
		 Iterator<String> iter=cadena.iterator();
		 while (iter.hasNext()) {		 
			 System.out.println(iter.next());
		 }
		 
		 for (String aux: cadena) {
			 System.out.println(aux);
		 }
		 System.out.println("------------------------");
		 
		 while (cadena.remove("one")) {			 
			 System.out.println("borramos una vez a one");
		 }
		 
		 
		 
		 
		 
		 
		 System.out.println("eliminamos a one "+ cadena.remove("one"));
		 
		 
		 cadena.addAll(eliminar);
		 cadena.clear();
		 System.out.println("hemos borrado todo");
		 for (int i=0;i<cadena.size();i++) {
			 System.out.println(cadena.get(i));
		 }
		 
		 
	}
	

}
