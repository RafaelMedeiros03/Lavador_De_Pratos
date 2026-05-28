import java.util.logging.Logger;

public class Lavador implements Runnable {

	private static final Logger logger = Logger.getLogger(Lavador.class.getName());

	private Escorredor escorredor;
	private PratosSujosFactory factory;
	private volatile boolean done = false;

	public Lavador(Escorredor escorredor, PratosSujosFactory factory) {
		this.escorredor = escorredor;
		this.factory = factory;
	}

	public void setDone(boolean done) {
		this.done = done;
	}

	@Override
	public void run() {
		logger.fine("lavador iniciou");

		while (!done) {
			Prato p = factory.getPratoSujo();
			logger.fine("pegou prato sujo: " + p);

			int tempo = 0;
			if (p.getSujeira() == NivelSujeira.BAIXO) {
				tempo = 3;
			} else if (p.getSujeira() == NivelSujeira.MEDIO) {
				tempo = 5;
			} else {
				tempo = 10;
			}

			logger.fine("lavando " + p + " por " + tempo + "ms");

			try {
				Thread.sleep(tempo);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}

			escorredor.colocar(p);
			logger.fine("colocou no escorredor: " + p);
		}

		logger.fine("lavador encerrou");
	}
}
