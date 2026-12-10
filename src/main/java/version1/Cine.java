package version1;

public class Cine {

	public static void main(String[] args) {
		ColaInfinita colaInfinita = new ColaInfinita();
		Thread hilo1 = new Thread(colaInfinita);
		
		Taquilla taquilla1 = new Taquilla();
		Taquilla taquilla2 = new Taquilla();
		Thread hilo2 = new Thread(taquilla1);
		Thread hilo3 = new Thread(taquilla2);
		hilo1.start();
		hilo2.start();
		hilo3.start();
		long tiempoInicio = System.currentTimeMillis();

		long tiempoTranscurrido = System.currentTimeMillis() - tiempoInicio;

		if (tiempoTranscurrido >= Configuracion.DURACION_30_MIN) {
		    System.out.println("Han pasado " + (tiempoTranscurrido / Configuracion.DIVISOR_1000_PARA_SACAR_SEGUNDOS) + " segundos");
		    colaInfinita.setCerrarCine(true);
		    hilo1.interrupt();
		    hilo2.interrupt();
		    hilo3.interrupt();
		}
		System.out.println("Clientes con entrada: " + Taquilla.getNumeroEntradas());
		System.out.println("Clientes sin entrada: "+ colaInfinita.clientesSinEntrada());
		System.out.println("Tiempo de tardanza de hilos: " + (taquilla1.getTiempoParaVenderEntradas() + taquilla2.getTiempoParaVenderEntradas()));
		
		
				

	}

}
