package bowling;

import java.util.List;

public class CalculateurScore {

    public int calculerScoreTotal(List<Tour> tours) {
        int scoreTotal = 0;
        
        for (int i = 0; i < tours.size(); i++) {
            Tour tour = tours.get(i);
            
            if (tour.estDernierTour()) {
                scoreTotal += calculerScoreDernierTour(tour);
            } else {
                scoreTotal += calculerScoreTour(tour, tours, i);
            }
        }
        
        return scoreTotal;
    }
  
    private int calculerScoreTour(Tour tour, List<Tour> tours, int indexTour) {
        int score = tour.getQuillesAbattuesTour();
        
        if (tour.estStrike()) {
            score += obtenirBonusStrike(tours, indexTour);
        } else if (tour.estSpare()) {
            score += obtenirBonusSpare(tours, indexTour);
        }
        
        return score;
    }

    private int calculerScoreDernierTour(Tour dernierTour) {
        return dernierTour.getQuillesAbattuesTour();
    }

    private int obtenirBonusStrike(List<Tour> tours, int indexTourStrike) {
        int bonus = 0;
        int lancersComptes = 0;
        
        for (int i = indexTourStrike + 1; i < tours.size() && lancersComptes < 2; i++) {
            Tour tourSuivant = tours.get(i);
            List<Lancer> lancers = tourSuivant.getLancers();
            
            for (int j = 0; j < lancers.size() && lancersComptes < 2; j++) {
                bonus += lancers.get(j).getQuillesAbattues();
                lancersComptes++;
            }
        }
        
        return bonus;
    }

    private int obtenirBonusSpare(List<Tour> tours, int indexTourSpare) {
        for (int i = indexTourSpare + 1; i < tours.size(); i++) {
            Tour tourSuivant = tours.get(i);
            List<Lancer> lancers = tourSuivant.getLancers();
            
            if (!lancers.isEmpty()) {
                return lancers.get(0).getQuillesAbattues();
            }
        }
        
        return 0; 
    }
}
