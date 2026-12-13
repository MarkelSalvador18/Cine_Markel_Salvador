package version2;

import java.util.Random;
import java.util.concurrent.Semaphore;


public class Taquilla implements Runnable {

	private static int numeroEntradas;
	private long tiempoParaVenderEntradas;
	private ColaInfinita cola;
	Semaphore semaforo = new Semaphore(1);
	
	public Taquilla() {
		this.numeroEntradas = 0;
		this.tiempoParaVenderEntradas = System.currentTimeMillis();
	}
	
	@Override
	public void run() {
		while(numeroEntradas < Configuracion.NUM_ENTRADAS) {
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
	
	public static int getNumeroEntradas() {
		return numeroEntradas;
	}

	public static void setNumeroEntradas(int numeroEntradas) {
		Taquilla.numeroEntradas = numeroEntradas;
	}

	public long getTiempoParaVenderEntradas() {
		long tiempo = 0;
		for (int i = 0; i < Configuracion.NUM_TAQUILLAS; i++) {
			tiempo = tiempo + tiempoParaVenderEntradas;
		}
		return tiempoParaVenderEntradas;
	}
}
