package version2;

import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;


public class ColaInfinita implements Runnable{

	private AtomicInteger[] colas;
	private Semaphore[] semaforos;
	private volatile boolean cerrarCine;
	
	
	public ColaInfinita(AtomicInteger[] colas, Semaphore[] semaforos) {
		this.colas = colas;
		this.semaforos = semaforos;
	}
	
	int colaElegida;
	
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
					
					colaElegida = r.nextInt(colas.length);
					
					semaforos[colaElegida].acquire();
					
					if(colas[colaElegida].get() < Configuracion.NUM_PERSONAS_POR_COLA) {
						colas[colaElegida].incrementAndGet();
						
					}
					semaforos[colaElegida].release();
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
	}
	
	public int clientesSinEntrada() {
		int personasSinEntrada = 0;
		for (int i = 0; i < colas.length; i++) {
			personasSinEntrada = personasSinEntrada + colas[i].get();
		}
		return personasSinEntrada;
	}
	
	public boolean isCerrarCine() {
		return cerrarCine;
	}

	public void setCerrarCine(boolean cerrarCine) {
		this.cerrarCine = cerrarCine;
	}

	public void venderEntrada() {
		this.colas[colaElegida].decrementAndGet();
	}

}
