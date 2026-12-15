package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class GameRunTest {

	@Test
	void tourNormalSansBonus() {
		Tour tour = new Tour(1, null);
		tour.enregistreLancer(3);
		assertFalse(tour.estTermine());
		tour.enregistreLancer(5);
		assertTrue(tour.estTermine());
		assertFalse(tour.estStrike());
		assertFalse(tour.estSpare());
		assertEquals(8, tour.score());
	}

	@Test
	void spareAvecBonus() {
		Tour suivant = new Tour(2, null);
		Tour tour = new Tour(1, suivant);
		tour.enregistreLancer(4);
		tour.enregistreLancer(6);
		assertTrue(tour.estSpare());
		suivant.enregistreLancer(5);
		assertEquals(15, tour.score());
	}

	@Test
	void strikeAvecBonusSurDeuxTours() {
		Tour troisieme = new Tour(3, null);
		Tour deuxieme = new Tour(2, troisieme);
		Tour premier = new Tour(1, deuxieme);
		premier.enregistreLancer(10);
		deuxieme.enregistreLancer(10);
		troisieme.enregistreLancer(7);
		assertEquals(27, premier.score());
	}

	@Test
	void lancerDansUnTourTermineInterdit() {
		Tour tour = new Tour(1, null);
		tour.enregistreLancer(10);
		assertThrows(IllegalStateException.class, () -> tour.enregistreLancer(0));
	}

	@Test
	void dernierTourTroisStrikes() {
		DernierTour tour = new DernierTour(10);
		tour.enregistreLancer(10);
		tour.enregistreLancer(10);
		tour.enregistreLancer(10);
		assertTrue(tour.estTermine());
		assertEquals(30, tour.score());
	}

	@Test
	void dernierTourStrikePuisNonStrikeLimiteLaTroisiemeBoule() {
		DernierTour tour = new DernierTour(10);
		tour.enregistreLancer(10);
		tour.enregistreLancer(2);
		assertThrows(IllegalArgumentException.class, () -> tour.enregistreLancer(9));
		tour.enregistreLancer(8);
		assertEquals(20, tour.score());
	}
}
