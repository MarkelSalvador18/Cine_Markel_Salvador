package version2;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Cine {

	public static void main(String[] args) {
		
		generarColas();
		generarTaquillas();
		
	}
	
	public static void generarColas() {
		AtomicInteger[] colas = new AtomicInteger[Configuracion.NUM_COLAS];
		Semaphore[] semaforos = new Semaphore[Configuracion.NUM_COLAS];
		
		for (int i = 0; i < Configuracion.NUM_COLAS; i++) {
			colas[i] = new AtomicInteger(0);
			semaforos[i] = new Semaphore(1);
			
			ColaInfinita colaInfinita = new ColaInfinita(colas, semaforos);
			Thread hilo = new Thread(colaInfinita);
			hilo.start();
		}
		System.out.println("Se han generado " + Configuracion.NUM_COLAS +  " colas");
	}
	
	public static void generarTaquillas() {
		for (int i = 0; i < Configuracion.NUM_TAQUILLAS; i++) {
			Taquilla taquilla = new Taquilla();
			Thread hilo = new Thread(taquilla);
			hilo.start();
		}
		System.out.println("Se han generado " + Configuracion.NUM_TAQUILLAS + " taquillas");
	}
}
