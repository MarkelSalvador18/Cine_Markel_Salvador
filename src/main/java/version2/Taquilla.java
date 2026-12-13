package version2;

import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;


public class Taquilla implements Runnable {

	private static AtomicInteger numeroEntradas = new AtomicInteger(0);
	private long tiempoVenderEntradas = 0;
	private int[] colas;
	private boolean cerrarCine = false;
	private Semaphore[] semaforo;
	private Random random = new Random();
	
	public Taquilla(int[] colas, Semaphore[] semaforo) {
		this.colas = colas;
		this.semaforo = semaforo;
		
	}
	
	@Override
	public void run() {
		while(!cerrarCine && numeroEntradas.get() < Configuracion.NUM_ENTRADAS) {
			recogerClientes();
		}
		
	}
	
public void recogerClientes() {
		
		int tiempoParaVenderEntrada = random.nextInt(
				Configuracion.TIEMPO_MIN_VENTA, 
				Configuracion.TIEMPO_MAX_VENTA +1);
		
			try {
				
				Thread.sleep(tiempoParaVenderEntrada);
				if (cerrarCine) {
					return;
				}
				
				int colaElegida = random.nextInt(colas.length);
				semaforo[colaElegida].acquire();
				
				if (colas[colaElegida] > 0 && numeroEntradas.get() < Configuracion.NUM_ENTRADAS) {
                    colas[colaElegida]--;
                    numeroEntradas.incrementAndGet();
                    tiempoVenderEntradas = tiempoVenderEntradas + tiempoParaVenderEntrada;
                }
				semaforo[colaElegida].release();;
			} catch (InterruptedException e) {
				cerrarCine = true;
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
			
	}
	
	public void detener() {
		cerrarCine = true;
	}
	
	public static int getNumeroEntradas() {
		return numeroEntradas.get();
	}

	public static void setNumeroEntradas(int numeroEntrada) {
		numeroEntradas.set(numeroEntrada);
	}

	public long getTiempoParaVenderEntradas() {
		return tiempoVenderEntradas;
	}
}
