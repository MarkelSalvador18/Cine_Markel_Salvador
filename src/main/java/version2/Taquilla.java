package version2;



public class Taquilla implements Runnable {

	private static int numeroEntradas;
	private long tiempoParaVenderEntradas;
	private ColaInfinita cola;
	
	public Taquilla() {
		this.numeroEntradas = 0;
		this.tiempoParaVenderEntradas = System.currentTimeMillis();
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}
	
	public static int getNumeroEntradas() {
		return numeroEntradas;
	}

	public static void setNumeroEntradas(int numeroEntradas) {
		Taquilla.numeroEntradas = numeroEntradas;
	}

	public long getTiempoParaVenderEntradas() {
		return tiempoParaVenderEntradas;
	}
}
