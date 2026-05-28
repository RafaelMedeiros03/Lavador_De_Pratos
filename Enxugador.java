import java.util.Random;
import java.util.logging.Logger;

public class Enxugador implements Runnable {

	private static final Logger logger = Logger.getLogger(Enxugador.class.getName());

	private Escorredor escorredor;
	private volatile boolean done = false;
	private Random rand = new Random();

	public Enxugador(Escorredor escorredor) {
		this.escorredor = escorredor;
	}

	public void setDone(boolean done) {
		this.done = done;
	}

	@Override
	public void run() {
		logger.fine("enxugador iniciou");

		while (!done) {
			Prato p = escorredor.retirar();

			if (p == null) {
				return;
			}

			logger.fine("pegou prato para enxugar: " + p);

			int tempo = 3 + rand.nextInt(8);
			logger.fine("enxugando " + p + " por " + tempo + "ms");

			try {
				Thread.sleep(tempo);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}

			logger.fine("terminou de enxugar: " + p);
		}

		logger.fine("enxugador encerrou");
	}
}
