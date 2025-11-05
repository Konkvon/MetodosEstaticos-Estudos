package app;

import java.util.Locale;
import java.util.Scanner;
import entities.Cambio;

public class App {
		public static void main(String[]args) {
			Locale.setDefault(Locale.US);
			Scanner sc = new Scanner (System.in);
			
			System.out.println("How much is the dollar cotation rn?");
			Double dolar = sc.nextDouble();
			System.out.println("How much do you want in dollars?");
			Double dolarval = sc.nextDouble();
			
			Cambio.Dolar(dolar,dolarval);
			
			sc.close();
		}
	}
