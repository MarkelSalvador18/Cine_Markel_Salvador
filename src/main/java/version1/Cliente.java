package version1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Cliente {

	
	private final List<Cliente> listaClientes = new ArrayList<>();
	private Configuracion config;
	private int contador = 1;
	
	public Cliente(int i) {
		// TODO Auto-generated constructor stub
	}

	public void generarCli() {
		int cantidad = ThreadLocalRandom.current().nextInt(
				config.MIN_CLIENTES_POR_MINUTO,
				config.MAX_CLIENTES_POR_MINUTO);
		
		for (int i = 0; i < cantidad; i++) {
			listaClientes.add(new Cliente(contador++));
		}
	}
	
	public void iniciarCadaMinuto() {
	    Thread hilo = new Thread(new Runnable() {
	        @Override
	        public void run() {
	            while (true) {
	            	generarCli();
	            dormirMinuto();
	            }
	        }
	    });
	    hilo.start();
	}
	
	private void dormirMinuto() {
	    try {
	        Thread.sleep(config.UN_MINUTO);
	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	    }
	}
	
}
