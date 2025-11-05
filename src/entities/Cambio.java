package entities;

public class Cambio {
	
	public static void Dolar(Double dolar, Double dolarval) {
		System.out.println( dolar * (dolarval + (dolarval / 100 * 6)));
	}
}
