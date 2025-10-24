package es.upm.dit.aled.concurrencia;

import java.awt.Toolkit;

public class Pitiditos extends Thread{
	
	@Override
	public void run() {
		while (true) {
			try {
				sleep(666);
				Toolkit.getDefaultToolkit().beep();
			} catch (InterruptedException e) {
				return;
			}
			
		}
	}
}
