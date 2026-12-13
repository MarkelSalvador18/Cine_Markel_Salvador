package version2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;


public class Cine {
	
	private static ColaInfinita colaInfinita;
	private static Taquilla taquilla;
	
	public static List<Thread> hilos = new ArrayList<>();
	
	public static void main(String[] args) {
		
		generarColas();
		generarTaquillas();
		
		long tiempoInicio = System.currentTimeMillis();
		long tiempoTranscurrido = System.currentTimeMillis() - tiempoInicio;
		
		if (tiempoTranscurrido >= Configuracion.DURACION_30_MIN) {
			System.out.println("Han pasado " + (tiempoTranscurrido / Configuracion.DIVISOR_1000_PARA_SACAR_SEGUNDOS) + " segundos");
			cerrarHilos();
			colaInfinita.setCerrarCine(true);
		}
		
		System.out.println("Clientes con entrada: " + Taquilla.getNumeroEntradas());
		System.out.println("Clientes sin entrada: "+ colaInfinita.clientesSinEntrada());
		System.out.println("Tiempo de tardanza de hilos: " + (taquilla.getTiempoParaVenderEntradas()));
		
	}
	
	public static void generarColas() {
		
		AtomicInteger[] colas = new AtomicInteger[Configuracion.NUM_COLAS];
		Semaphore[] semaforos = new Semaphore[Configuracion.NUM_COLAS];
		
		for (int i = 0; i < Configuracion.NUM_COLAS; i++) {
			colas[i] = new AtomicInteger(0);
			semaforos[i] = new Semaphore(1);
			
			colaInfinita = new ColaInfinita(colas, semaforos);
			Thread hilo = new Thread(colaInfinita);
			hilos.add(hilo);
			hilo.start();
		}
		System.out.println("Se han generado " + Configuracion.NUM_COLAS +  " colas");
	}
	
	public static void generarTaquillas() {
		for (int i = 0; i < Configuracion.NUM_TAQUILLAS; i++) {
			taquilla = new Taquilla();
			Thread hilo = new Thread(taquilla);
			hilos.add(hilo);
			hilo.start();
		}
		System.out.println("Se han generado " + Configuracion.NUM_TAQUILLAS + " taquillas");
	}
	
	public static void cerrarHilos() {
		for (Thread h: hilos) {
			h.interrupt();
		}
	}
}
