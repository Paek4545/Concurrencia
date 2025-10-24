package es.upm.dit.aled.concurrencia;

import java.time.LocalDateTime;

// Nuestra clase ha de extender la clase Thread
public class Reloj extends Thread{
	
	
	// Ha de implementar el método run
	@Override
	public void run() {
		while (true) {
			try {
				sleep(1000);
			} catch (InterruptedException e) {
				return;
			}
			System.out.println(LocalDateTime.now().toString());
		}
	}
}
