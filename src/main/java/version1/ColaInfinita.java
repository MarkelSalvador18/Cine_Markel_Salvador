package version1;

import java.util.Random;

public class ColaInfinita implements Runnable {

	private int cola;
	private boolean cerrarCine;
	
	
	public ColaInfinita() {
		this.cola = 0;
		this.cerrarCine = false;
	}

	@Override
	public void run() {
	
		while (cerrarCine) {
			crearClientes();
		}
	}
	
	public boolean isCerrarCine() {
		return cerrarCine;
	}

	public void setCerrarCine(boolean cerrarCine) {
		this.cerrarCine = cerrarCine;
	}

	public void crearClientes() {
		Random r = new Random();
		
		int clientes = r.nextInt(
				Configuracion.MIN_CLIENTES_POR_MINUTO, 
				Configuracion.MAX_CLIENTES_POR_MINUTO +1);
		int tiempoPorCliente = 60000 / clientes;
			
			for (int i = 0; i < clientes; i++) {
				try {
					Thread.sleep(tiempoPorCliente);
					
					cola = cola +1;
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
	}

	public int clientesSinEntrada() {
		return cola;
	}

	public void venderEntrada() {
		this.cola = this.cola -1;
	}
	
	
}
