import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class App {

	private static final Logger logger = Logger.getLogger(App.class.getName());

	private Escorredor escorredor;
	private PratosSujosFactory factory;
	private Lavador lavador;
	private Enxugador enxugador;
	private Thread tLavador;
	private Thread tEnxugador;

	public App() {
		escorredor = new Escorredor(5);
		factory = new PratosSujosFactory();
		lavador = new Lavador(escorredor, factory);
		enxugador = new Enxugador(escorredor);
	}

	public void work() {
		logger.info("iniciando...");
		tLavador = new Thread(lavador, "Thread-Lavador");
		tEnxugador = new Thread(enxugador, "Thread-Enxugador");
		tLavador.start();
		tEnxugador.start();
	}

	public void stop() {
		logger.info("encerrando...");
		lavador.setDone(true);
		enxugador.setDone(true);
		tLavador.interrupt();
		tEnxugador.interrupt();

		try {
			tLavador.join();
			tEnxugador.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		logger.info("encerrado.");
	}

	public static void main(String[] args) throws InterruptedException {
		Logger root = Logger.getLogger("");
		for (var h : root.getHandlers()) {
			root.removeHandler(h);
		}
		ConsoleHandler handler = new ConsoleHandler();
		handler.setLevel(Level.FINE);
		root.addHandler(handler);
		root.setLevel(Level.FINE);

		App app = new App();
		app.work();

		Thread.sleep(2 * 60 * 1000);

		app.stop();
	}
}
