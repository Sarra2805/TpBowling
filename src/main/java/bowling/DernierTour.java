package bowling;

public class DernierTour extends Tour {

	public DernierTour(int numero) {
		super(numero, null);
	}

	@Override
	public boolean estTermine() {
		int n = lancers.size();
		if (n == 3) {
			return true;
		}
		if (n == 2) {
			return lancers.get(0) + lancers.get(1) < NOMBRE_DE_QUILLES;
		}
		return false;
	}

	@Override
	protected int quillesDebout() {
		int n = lancers.size();
		if (n == 0) {
			return NOMBRE_DE_QUILLES;
		}
		if (n == 1) {
			if (lancers.get(0) == NOMBRE_DE_QUILLES) {
				return NOMBRE_DE_QUILLES;
			}
			return NOMBRE_DE_QUILLES - lancers.get(0);
		}
		boolean spare = lancers.get(0) + lancers.get(1) == NOMBRE_DE_QUILLES;
		boolean strike = lancers.get(1) == NOMBRE_DE_QUILLES;
		if (spare || strike) {
			return NOMBRE_DE_QUILLES;
		}
		return NOMBRE_DE_QUILLES - lancers.get(1);
	}

	@Override
	public int score() {
		return quillesAbattues();
	}
}
