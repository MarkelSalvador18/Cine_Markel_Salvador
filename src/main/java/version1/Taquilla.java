package version1;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class Taquilla implements Runnable {

	private static int numeroEntradas;
	private ColaInfinita cola;
	Semaphore semaforo = new Semaphore(1);
	
	public Taquilla() {
		this.numeroEntradas = 0;
	}
	
	@Override
	public void run() {
		while (numeroEntradas < 200) {
			recogerClientes();
		}
		
	}
	
	public void recogerClientes() {
		
		Random r = new Random();
		int tiempoParaVenderEntrada = r.nextInt(
				Configuracion.TIEMPO_MIN_VENTA, 
				Configuracion.TIEMPO_MAX_VENTA +1);
		
			try {
				
				Thread.sleep(tiempoParaVenderEntrada);
				semaforo.acquire();
				numeroEntradas++;
				cola.venderEntrada();
				semaforo.release();
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		
		
		
	}

}
