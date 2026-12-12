package version2;

import java.util.Random;
import java.util.concurrent.Semaphore;

import version1.Configuracion;

public class ColaInfinita implements Runnable{

	private int cola;
	private boolean cerrarCine;
	Semaphore semaforo = new Semaphore(10);
	
	public ColaInfinita() {
		this.cola = 0;
		this.cerrarCine = false;
	}
	
	
	@Override
	public void run() {
		Random r = new Random();
		
		int clientes = r.nextInt(
				Configuracion.MIN_CLIENTES_POR_MINUTO, 
				Configuracion.MAX_CLIENTES_POR_MINUTO +1);
		int tiempoPorCliente = 60000 / clientes;
			
			for (int i = 0; i < clientes; i++) {
				try {
					Thread.sleep(tiempoPorCliente);
					semaforo.acquire();
					cola = cola +1;
					semaforo.release();
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
		
	}
	
	
	
	public boolean isCerrarCine() {
		return cerrarCine;
	}

	public void setCerrarCine(boolean cerrarCine) {
		this.cerrarCine = cerrarCine;
	}






	
}
