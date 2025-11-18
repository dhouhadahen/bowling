package bowling;

import java.util.ArrayList;
import java.util.List;


public class PartieMonoJoueur {

	private final List<Tour> tours;
	private final CalculateurScore calculateurScore;
	private Tour tourCourant;


	public PartieMonoJoueur() {
		this.tours = new ArrayList<>();
		this.calculateurScore = new CalculateurScore();
		this.tourCourant = new Tour(1);
	}


	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTerminee()) {
			throw new IllegalStateException("La partie est terminée");
		}

		Lancer lancer = new Lancer(nombreDeQuillesAbattues);
		boolean tourContinue = tourCourant.ajouterLancer(lancer);

		if (tourCourant.estTermine()) {
			tours.add(tourCourant);
			
			if (tours.size() < 10) {
				tourCourant = new Tour(tours.size() + 1);
			} else {
				tourCourant = null; 
			}
			return false;
		}

		return tourContinue;
	}


	public int score() {
		List<Tour> toursComplets = new ArrayList<>(tours);
		
		if (!estTerminee()) {
			if (tourCourant != null) {
				Tour tourSimule = simulerFinTour(tourCourant);
				toursComplets.add(tourSimule);
			}
			
			for (int i = toursComplets.size(); i < 10; i++) {
				Tour tourVide = new Tour(i + 1);
				tourVide.ajouterLancer(new Lancer(0));
				if (!tourVide.estTermine()) {
					tourVide.ajouterLancer(new Lancer(0));
				}
				toursComplets.add(tourVide);
			}
		}

		return calculateurScore.calculerScoreTotal(toursComplets);
	}


	private Tour simulerFinTour(Tour tour) {
		Tour tourSimule = new Tour(tour.getNumeroTour());
		
		for (Lancer lancer : tour.getLancers()) {
			tourSimule.ajouterLancer(lancer);
		}
		
		while (!tourSimule.estTermine()) {
			tourSimule.ajouterLancer(new Lancer(0));
		}
		
		return tourSimule;
	}

	public boolean estTerminee() {
		return tours.size() == 10 && tourCourant == null;
	}

	public int numeroTourCourant() {
		if (estTerminee()) {
			return 0;
		}
		return tourCourant != null ? tourCourant.getNumeroTour() : 0;
	}


	public int numeroProchainLancer() {
		if (estTerminee()) {
			return 0;
		}
		return tourCourant != null ? tourCourant.getNombreLancers() + 1 : 0;
	}

}
