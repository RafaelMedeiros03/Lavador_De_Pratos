import java.util.Random;

public class Prato {

	private static int serial = 1;
	private int numeroSerie;
	private NivelSujeira sujeira;
	private static Random rand = new Random();

	public Prato() {
		this.numeroSerie = serial++;
		this.sujeira = sortearSujeira();
	}

	private NivelSujeira sortearSujeira() {
		int n = rand.nextInt(10);
		if (n < 3) {
			return NivelSujeira.BAIXO;
		} else if (n < 9) {
			return NivelSujeira.MEDIO;
		} else {
			return NivelSujeira.ENGORDURADO;
		}
	}

	public int getNumeroSerie() {
		return numeroSerie;
	}

	public NivelSujeira getSujeira() {
		return sujeira;
	}

	@Override
	public String toString() {
		return "Prato[serie=" + numeroSerie + ", sujeira=" + sujeira + "]";
	}
}
