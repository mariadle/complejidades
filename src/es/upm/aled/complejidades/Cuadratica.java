package es.upm.aled.complejidades;

public class Cuadratica implements Busqueda {
	 public boolean buscar(int[] datos, int objetivo) {
		for(int i=0; i<datos.length; i++) {
			for(int j=0; j<datos.length;j++) {
				if(datos[i]== objetivo && datos[j]==objetivo)
					return true;
			}
		}
	 return false;
	 }
	public String nombre() {
		return "Búsqueda cuadratica O(n^2)";
		
	}

}
