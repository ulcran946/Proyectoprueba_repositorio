package Tema5;

import java.util.Objects;

public class Coche {
	private String matricula;
	private int puerta;
	private double cilindrada;	
	private String color;	

	public Coche(String matricula,int puerta,double cilindrada,String color) {
		this.matricula=matricula;
		this.puerta=puerta;
		this.cilindrada=cilindrada;
		this.color=color;
	}
	
	 Coche() {
		cilindrada=100;
		matricula="pepe";
	}
	
	
	/**
	 * @return the cilindrada
	 */
	double getCilindrada() {
		return cilindrada;
	}

	/**
	 * @param cilindrada the cilindrada to set
	 */
	void setCilindrada(double cilindrada) {
		this.cilindrada = cilindrada;
	}
   
	@Override
	public String toString() {
		return "Coche [matricula=" + matricula + ", puerta=" + puerta + ", cilindrada=" + cilindrada + ", color="
				+ color + "]";
	}
	

	@Override
	public int hashCode() {
		return Objects.hash(cilindrada, color, matricula, puerta);
	}


 public static void main (String args[]) {
	 
	 Coche c=new Coche();
	 Coche c1=new Coche();
	 c1.setCilindrada(200);
	 c.setCilindrada(100);
	 System.out.println(c.equals(c1));
	 
 }

 @Override
 public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (!(obj instanceof Coche))
		return false;
	Coche other = (Coche) obj;
	return Double.doubleToLongBits(cilindrada) == Double.doubleToLongBits(other.cilindrada)
			&& Objects.equals(color, other.color) && Objects.equals(matricula, other.matricula)
			&& puerta == other.puerta;
 }
	

}
