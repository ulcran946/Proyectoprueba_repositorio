package Tema5;

public class Televisor {
	 private int canal;
	 private int volumen;
	 public Televisor() {canal = 1; volumen = 5; };
	 public Televisor()(int valorCanal) {  
		 setCanal(valorCanal);
	 }   
	 public Televisor(int valorVolumen) {  
		 setVolumen(valorVolumen);
	 }   
	 //Canal
	 public void subirCanal() { setCanal(canal + 1); }
	 public void bajarCanal() { setCanal(canal - 1); }
	 public int getCanal()    { return canal;        }
	 public void setCanal(int valorCanal) { 
		 if (valorCanal < 1 || valorCanal >= 100) canal = 1;
		 else  canal = valorCanal; }
	 //Volumen
	 public void subirVolumen() { setCanal(volumen + 1); }
	 public void bajarVolumen() { setCanal(volumen - 1); }
	 public int getVolumen()    { return volumen;        }
	 public void setVolumen(int valorVolumen) { 
		 if (valorVolumen < 1 || valorVolumen >= 100) volumen = 1;
		 else  volumen = valorVolumen; }
}
