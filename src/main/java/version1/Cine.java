package version1;

import java.util.ArrayList;
import java.util.List;

public class Cine {

	
	
	private String nombre;
	private List<Entrada> listaEntradas;

	
	public Cine(String nombre) {
		this.nombre = nombre;
		this.listaEntradas = new ArrayList<>(Configuracion.NUM_ENTRADAS);
		for (int i = 1; i <= Configuracion.NUM_ENTRADAS; i++) {
			this.listaEntradas.add(new Entrada());
		}
	}
	
}
