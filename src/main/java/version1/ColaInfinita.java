package version1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class ColaInfinita {

	private List<Cliente> clienteConEntrada;
	private List<Cliente> clientesEnEsperaDeEntrar;
	private List<Cliente> clientesEnProcesoDeObtenerEntrada;
	
	private Semaphore semaforoColaInfinita = new Semaphore(15);
	
	public ColaInfinita() {
		this.clienteConEntrada = new ArrayList<>();
		this.clientesEnProcesoDeObtenerEntrada = new ArrayList<>();
		this.clientesEnEsperaDeEntrar = new ArrayList<>();
	}
	
	public void agregarClientes(ArrayList<Cliente> clientes) throws InterruptedException {
		logConTimestamp("La cola recibe clientes");
		semaforoColaInfinita.acquire();
		this.clientesEnEsperaDeEntrar.addAll(clientes);
		this.clientesEnProcesoDeObtenerEntrada.addAll(clientes);
		semaforoColaInfinita.release();
	}
	
	
	
	private void logConTimestamp(String log){
    	System.err.println("["+Thread.currentThread().threadId()+"] Log: " + log);
    }
}
