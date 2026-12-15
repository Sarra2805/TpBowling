package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SinglePlayerGameTest {

	private PartieMonoJoueur partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMonoJoueur();
	}

	private void lancerPlusieurs(int nombreDeLancers, int quillesAbattues) {
		for (int i = 0; i < nombreDeLancers; i++) {
			partie.enregistreLancer(quillesAbattues);
		}
	}

	@Test
	void unSpare() {
		partie.enregistreLancer(6);
		partie.enregistreLancer(4);
		partie.enregistreLancer(5);
		lancerPlusieurs(17, 0);
		assertEquals(20, partie.score());
	}

	@Test
	void unStrike() {
		partie.enregistreLancer(10);
		partie.enregistreLancer(7);
		partie.enregistreLancer(2);
		lancerPlusieurs(16, 0);
		assertEquals(28, partie.score());
	}

	@Test
	void troisStrikesDeSuite() {
		lancerPlusieurs(3, 10);
		lancerPlusieurs(14, 0);
		assertEquals(60, partie.score());
	}

	@Test
	void que9et1Spare() {
		for (int i = 0; i < 10; i++) {
			partie.enregistreLancer(9);
			partie.enregistreLancer(1);
		}
		partie.enregistreLancer(9);
		assertEquals(190, partie.score());
		assertTrue(partie.estTerminee());
	}

	@Test
	void exempleDeLaFeuilleDeScore() {
		partie.enregistreLancer(10);
		partie.enregistreLancer(7);
		partie.enregistreLancer(3);
		partie.enregistreLancer(9);
		partie.enregistreLancer(0);
		partie.enregistreLancer(10);
		partie.enregistreLancer(8);
		partie.enregistreLancer(2);
		assertEquals(78, partie.score());
	}

	@Test
	void scoreEnCoursDePartieAvecStrike() {
		partie.enregistreLancer(10);
		assertEquals(10, partie.score());
		partie.enregistreLancer(3);
		assertEquals(16, partie.score());
	}

	@Test
	void spareAuDernierTour() {
		lancerPlusieurs(18, 0);
		partie.enregistreLancer(7);
		assertTrue(partie.enregistreLancer(3), "Spare au dernier tour -> boule supplémentaire");
		assertEquals(3, partie.numeroProchainLancer());
		assertFalse(partie.enregistreLancer(5));
		assertEquals(15, partie.score());
		assertTrue(partie.estTerminee());
	}

	@Test
	void strikeAuDernierTour() {
		lancerPlusieurs(18, 0);
		assertTrue(partie.enregistreLancer(10));
		assertTrue(partie.enregistreLancer(4));
		assertFalse(partie.enregistreLancer(5));
		assertEquals(19, partie.score());
		assertTrue(partie.estTerminee());
	}

	@Test
	void strikePuisSpareAuDernierTour() {
		lancerPlusieurs(18, 0);
		partie.enregistreLancer(10);
		partie.enregistreLancer(4);
		partie.enregistreLancer(6);
		assertEquals(20, partie.score());
		assertTrue(partie.estTerminee());
	}

	@Test
	void dernierTourSansBonus() {
		lancerPlusieurs(18, 0);
		partie.enregistreLancer(3);
		assertFalse(partie.enregistreLancer(4), "Ni strike ni spare -> pas de 3e boule");
		assertTrue(partie.estTerminee());
		assertEquals(7, partie.score());
	}

	@Test
	void enregistreLancerIndiqueSiLeTourContinue() {
		assertTrue(partie.enregistreLancer(3), "Il reste un lancer dans le tour");
		assertEquals(1, partie.numeroTourCourant());
		assertEquals(2, partie.numeroProchainLancer());
		assertFalse(partie.enregistreLancer(4), "Le tour est fini");
		assertEquals(2, partie.numeroTourCourant());
		assertEquals(1, partie.numeroProchainLancer());
	}

	@Test
	void finDePartie() {
		lancerPlusieurs(20, 0);
		assertTrue(partie.estTerminee());
		assertEquals(0, partie.numeroTourCourant());
		assertEquals(0, partie.numeroProchainLancer());
	}

	@Test
	void nombreDeQuillesNegatifInterdit() {
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(-1));
	}

	@Test
	void plusDeDixQuillesInterdit() {
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(11));
	}

	@Test
	void plusDeQuillesQueDeQuillesDeboutInterdit() {
		partie.enregistreLancer(7);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(4),
				"Il ne reste que 3 quilles debout");
	}

	@Test
	void troisiemeBouleDuDernierTourLimitee() {
		lancerPlusieurs(18, 0);
		partie.enregistreLancer(10);
		partie.enregistreLancer(4);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(7),
				"Après 10 puis 4, il ne reste que 6 quilles");
	}
}
