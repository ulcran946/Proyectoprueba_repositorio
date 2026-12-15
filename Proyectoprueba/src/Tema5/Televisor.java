package Tema5;

public class Televisor {
	 private int canal;
	 private int volumen;
	 private int intensidad;
	 private int color;
	 public Televisor() {canal = 1; volumen = 5;color = 1; intensidad = 1; };
	/* public Televisor(int valorCanal) {  
		 setCanal(valorCanal);
	 }   
	 public Televisor(int valorVolumen) {  
		 setVolumen(valorVolumen);
	 }   
	 public Televisor(int valorColor) {  
		 setVolumen(valorColor);
	 }   
	 public Televisor(int valorIntensidad) {  
		 setVolumen(valorIntensidad);
	 }   */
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
	//Color
		 public void subirColor() { setCanal(color + 1); }
		 public void bajarColor() { setCanal(color - 1); }
		 public int getColor()    { return color;        }
		 public void setColor(int valorColor) { 
			 if (valorColor < 1 || valorColor >= 100) color = 1;
			 else  color = valorColor; }
	 //Intensidad
		 public void subirIntensidad() { setCanal(intensidad + 1); }
		 public void bajarIntensidad() { setCanal(intensidad - 1); }
		 public int getIntensidad()    { return intensidad;        }
		 public void setIntensidad(int valorIntensidad) { 
			 if (valorIntensidad < 1 || valorIntensidad >= 100) intensidad = 1;
			 else  intensidad = valorIntensidad; }
}
