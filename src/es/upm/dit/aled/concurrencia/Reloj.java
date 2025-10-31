package es.upm.dit.aled.concurrencia;

import java.time.LocalDateTime;
import java.util.Scanner;

// Nuestra clase ha de extender la clase Thread
public class Reloj extends Thread{
	
	
	// Ha de implementar el método run
	@Override
	public void run() {
		Scanner sc = new Scanner(System.in);
		while (true) {
			try {
				sleep(1000);
				
			} catch (InterruptedException e) {
				return;
			}
			System.out.println(LocalDateTime.now().toString());
			String linea = sc.nextLine();
		}
	}
}
