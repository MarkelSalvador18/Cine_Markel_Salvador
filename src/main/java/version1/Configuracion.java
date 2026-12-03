package version1;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

public class Configuracion {

	public static final int TIEMPO_MIN_VENTA = 20;
	public static final int TIEMPO_MAX_VENTA = 30;
	
	//con esto consigo sacar un random por cada entrada que se venda
	public static final double TIEMPO_DE_VENTA_POR_ENTRADA = Math.floor(Math.random() 
			* (TIEMPO_MAX_VENTA - TIEMPO_MIN_VENTA + 1)) + TIEMPO_MIN_VENTA;
	
	//Cuenta atras de inicio de las taquillas
	public static final long DURACION_30_MIN = Duration.ofMinutes(30).toMillis();

	//Generar un random de clientes para que compren por minuto 
	public static final long UN_MINUTO = 60 * 1000;
	public static final int MIN_CLIENTES_POR_MINUTO = 10;
	public static final int MAX_CLIENTES_POR_MINUTO = 15;

	int aniadirClientes = ThreadLocalRandom.current().nextInt(
			MIN_CLIENTES_POR_MINUTO,
			MAX_CLIENTES_POR_MINUTO +1);
	
	//Configuracion para las entradas
	public static final int NUM_ENTRADAS = 200;
	
	
}