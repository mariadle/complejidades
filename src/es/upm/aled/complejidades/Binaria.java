package es.upm.aled.complejidades;

import java.util.Arrays;

public class Binaria implements Busqueda {
	public boolean buscar(int[] datos, int objetivo) {
		Arrays.sort(datos); //tengo que tener los datos ordenados
		int inicio=0, fin=datos.length-1;
		
		while(inicio<=fin) {
			int medio=(inicio + fin)/2;
			if(datos[medio]== objetivo)
				return true;
			if(datos[medio]<objetivo)
				inicio= medio+1;
			else fin=medio-1;	
		}
		return false;
}
	
	public String nombre () {
		return "Búsqueda binaria O(log n)";
	}
}
