package version2;

import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;


public class ColaInfinita implements Runnable{

	private int[] colas;
	private Semaphore[] semaforos;
	private boolean cerrarCine;
	
	
	public ColaInfinita(int[] colas, Semaphore[] semaforos) {
		this.colas = colas;
		this.semaforos = semaforos;
		this.cerrarCine = false;
	}
	
	int colaElegida;
	
	@Override
	public void run() {
		Random r = new Random();
		while(!cerrarCine) {
			int clientes = r.nextInt(
					Configuracion.MIN_CLIENTES_POR_MINUTO, 
					Configuracion.MAX_CLIENTES_POR_MINUTO +1);
			int tiempoPorCliente = 60000 / clientes;
				
			for (int i = 0; i < clientes && !cerrarCine; i++) {
				try {
					Thread.sleep(tiempoPorCliente);
					if (cerrarCine) {
						break;
					}

					int colaElegida = r.nextInt(colas.length);
					semaforos[colaElegida].acquire();
					try {
						if (colas[colaElegida] < Configuracion.NUM_PERSONAS_POR_COLA) {
							colas[colaElegida]++;
						}
					} finally {
						semaforos[colaElegida].release();
					}
				} catch (InterruptedException e) {
					e.printStackTrace();
					Thread.currentThread().interrupt();
					
					cerrarCine = true;
				}
			}
		}
		
	}
	
	public void detener() {
		this.cerrarCine = true;
	}

	public boolean isCerrarCine() {
		return cerrarCine;
	}
	
	public int clientesSinEntrada() {
		int personasSinEntrada = 0;
		for (int i = 0; i < colas.length; i++) {
			personasSinEntrada += colas[i];
		}
		return personasSinEntrada;
	}
	

}
