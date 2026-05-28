import java.util.logging.Logger;

public class Escorredor {

	private static final Logger logger = Logger.getLogger(Escorredor.class.getName());

	private Prato[] buffer;
	private int MAX;
	private int cabeca;
	private int cauda;
	private int quantidade;

	public Escorredor(int max) {
		this.MAX = max;
		this.buffer = new Prato[max];
		this.cabeca = 0;
		this.cauda = 0;
		this.quantidade = 0;
	}

	public synchronized void colocar(Prato p) {
		while (quantidade == MAX) {
			System.out.println("[Escorredor] cheio, quantidade: " + quantidade);
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}

		if (quantidade < 0 || quantidade > MAX) {
			System.out.println("ERRO: limite do escorredor violado!");
			System.exit(1);
		}

		buffer[cauda] = p;
		cauda = (cauda + 1) % MAX;
		quantidade++;

		logger.fine("colocou " + p + " | total: " + quantidade);

		if (quantidade == MAX) {
			System.out.println("[Escorredor] cheio, quantidade: " + quantidade);
		}

		notifyAll();
	}

	public synchronized Prato retirar() {
		while (quantidade == 0) {
			System.out.println("[Escorredor] vazio, quantidade: " + quantidade);
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return null;
			}
		}

		if (quantidade < 0 || quantidade > MAX) {
			System.out.println("ERRO: limite do escorredor violado!");
			System.exit(1);
		}

		Prato p = buffer[cabeca];
		buffer[cabeca] = null;
		cabeca = (cabeca + 1) % MAX;
		quantidade--;

		logger.fine("retirou " + p + " | total: " + quantidade);

		if (quantidade == 0) {
			System.out.println("[Escorredor] vazio, quantidade: " + quantidade);
		}

		notifyAll();
		return p;
	}

	public synchronized int getQuantidade() {
		return quantidade;
	}
}
