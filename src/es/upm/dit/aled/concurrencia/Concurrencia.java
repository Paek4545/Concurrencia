package es.upm.dit.aled.concurrencia;

public class Concurrencia {

	public static void main(String[] args) {
		Reloj r = new Reloj();
		// start() ejecuta run() y se "desentiende"
		r.start();
		Pitiditos p = new Pitiditos();
		p.start();
		try {
			 p.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Termino");
		
	}

}
