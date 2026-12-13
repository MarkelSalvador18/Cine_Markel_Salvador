package version2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;


public class Cine {
	
	private static List<ColaInfinita> colaInfinita = new ArrayList<>();
	private static List<Taquilla> taquillas = new ArrayList<>();
	
	public static int[] colas;
	public static Semaphore[] semaforos;
	public static List<Thread> hilos = new ArrayList<>();
	
	public static void main(String[] args) {
		
		generarColas();
		generarTaquillas();
		
		long tiempoInicio = System.currentTimeMillis();
		long tiempoTranscurrido = 0;
		
		while (tiempoTranscurrido < Configuracion.DURACION_30_MIN &&
					Taquilla.getNumeroEntradas() < Configuracion.NUM_ENTRADAS) {
		
			tiempoTranscurrido = System.currentTimeMillis() - tiempoInicio;
		}
		cerrarHilos();
		int clientesSinEntrada = colaInfinita.get(0).clientesSinEntrada();
		System.out.println("Clientes con entrada: " + Taquilla.getNumeroEntradas());
		System.out.println("Clientes sin entrada: "+ clientesSinEntrada);
		
		long tiempoTaquillas = 0;
		for (Taquilla t : taquillas) {
			tiempoTaquillas += t.getTiempoParaVenderEntradas();
		}
		System.out.println("Tiempo de tardanza de hilos: " + (tiempoTaquillas));
		
	}
	
	public static void generarColas() {
		
		colas = new int[Configuracion.NUM_COLAS];
		semaforos = new Semaphore[Configuracion.NUM_COLAS];
		
		for (int i = 0; i < Configuracion.NUM_COLAS; i++) {
			colas[i] = 0;
			semaforos[i] = new Semaphore(1);
			
			ColaInfinita ci = new ColaInfinita(colas, semaforos);
			colaInfinita.add(ci);
			
			Thread hilo = new Thread(ci);
			hilos.add(hilo);
			hilo.start();
		}
		System.out.println("Se han generado " + Configuracion.NUM_COLAS +  " colas");
	}
	
	public static void generarTaquillas() {
		for (int i = 0; i < Configuracion.NUM_TAQUILLAS; i++) {
			Taquilla t = new Taquilla(colas, semaforos);
			taquillas.add(t);
			
			Thread hilo = new Thread(t);
			hilos.add(hilo);
			hilo.start();
		}
		System.out.println("Se han generado " + Configuracion.NUM_TAQUILLAS + " taquillas");
	}
	
	public static void cerrarHilos() {
		for (ColaInfinita g : colaInfinita) {
			g.detener();
		}
		for (Taquilla t : taquillas) {
			t.detener();
		}
	}
}
