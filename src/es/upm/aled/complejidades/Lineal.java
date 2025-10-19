package es.upm.aled.complejidades;

public class Lineal implements Busqueda{
	public boolean buscar(int[] datos, int objetivo) {
		for(int valor: datos) {
			if(valor==objetivo)
				return true;
		}
		return false;
			
	}
	
	public String nombre () {
		return "Búsqueda lineal O(n)";
	}
	
	
}
