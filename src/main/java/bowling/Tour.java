package bowling;

import java.util.ArrayList;
import java.util.List;

public class Tour {

	public static final int NOMBRE_DE_QUILLES = 10;

	private final int numero;
	private final Tour suivant;
	protected final List<Integer> lancers = new ArrayList<>();

	public Tour(int numero, Tour suivant) {
		this.numero = numero;
		this.suivant = suivant;
	}

	public int getNumero() {
		return numero;
	}

	public Tour getSuivant() {
		return suivant;
	}

	public int nombreDeLancers() {
		return lancers.size();
	}

	public void enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTermine()) {
			throw new IllegalStateException("Le tour " + numero + " est terminé");
		}
		if (nombreDeQuillesAbattues < 0 || nombreDeQuillesAbattues > quillesDebout()) {
			throw new IllegalArgumentException("Nombre de quilles invalide : " + nombreDeQuillesAbattues);
		}
		lancers.add(nombreDeQuillesAbattues);
	}

	protected int quillesDebout() {
		return NOMBRE_DE_QUILLES - quillesAbattues();
	}

	public boolean estTermine() {
		return estStrike() || lancers.size() == 2;
	}

	public boolean estStrike() {
		return !lancers.isEmpty() && lancers.get(0) == NOMBRE_DE_QUILLES;
	}

	public boolean estSpare() {
		return lancers.size() == 2 && lancers.get(0) + lancers.get(1) == NOMBRE_DE_QUILLES;
	}

	public int quillesAbattues() {
		int total = 0;
		for (int quilles : lancers) {
			total += quilles;
		}
		return total;
	}

	protected int quillesDesProchainsLancers(int n) {
		int total = 0;
		int pris = Math.min(n, lancers.size());
		for (int i = 0; i < pris; i++) {
			total += lancers.get(i);
		}
		if (n > pris && suivant != null) {
			total += suivant.quillesDesProchainsLancers(n - pris);
		}
		return total;
	}

	public int score() {
		int bonus = 0;
		if (suivant != null) {
			if (estStrike()) {
				bonus = suivant.quillesDesProchainsLancers(2);
			} else if (estSpare()) {
				bonus = suivant.quillesDesProchainsLancers(1);
			}
		}
		return quillesAbattues() + bonus;
	}
}
