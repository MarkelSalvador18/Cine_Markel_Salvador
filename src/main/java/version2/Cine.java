package version2;

public class Cine {

	public static void main(String[] args) {
		
		generarColas();
		generarTaquillas();
		
		
		
	}
	
	public static void generarColas() {
		for (int i = 0; i < Configuracion.NUM_COLAS; i++) {
			ColaInfinita colaInfinita = new ColaInfinita();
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
