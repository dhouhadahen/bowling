package bowling;

import java.util.ArrayList;
import java.util.List;


public class Tour {
    private final List<Lancer> lancers;
    private final int numeroTour;
    private final boolean estDernierTour;

    public Tour(int numeroTour) {
        this.numeroTour = numeroTour;
        this.estDernierTour = (numeroTour == 10);
        this.lancers = new ArrayList<>();
    }


    public boolean ajouterLancer(Lancer lancer) {
        lancers.add(lancer);

        if (estDernierTour) {
            return gererDernierTour(lancer);
        }

        if (lancers.size() == 1 && lancer.estStrike()) {
            return false;
        }

        if (lancers.size() == 2) {
            return false;
        }

        return true;
    }


    private boolean gererDernierTour(Lancer lancer) {
        if (lancers.size() == 1) {
            if (lancer.estStrike()) {
                return true;
            }
            return true; 
        } else if (lancers.size() == 2) {
            if (estStrike() || estSpare()) {
                return true; 
            }
            return false; 
        } else {
            return false;
        }
    }


    public boolean estTermine() {
        if (estDernierTour) {
            if (lancers.size() == 2 && !estStrike() && !estSpare()) {
                return true;
            }
            return lancers.size() == 3;
        } else {
            return (lancers.size() == 1 && estStrike()) || lancers.size() == 2;
        }
    }


    public boolean estStrike() {
        return !lancers.isEmpty() && lancers.get(0).estStrike();
    }


    public boolean estSpare() {
        if (lancers.size() < 2) {
            return false;
        }
        if (estStrike()) {
            return false; 
        }
        return getQuillesAbattuesTour() == 10;
    }


    public int getQuillesAbattuesTour() {
        return lancers.stream().mapToInt(Lancer::getQuillesAbattues).sum();
    }

  
    public List<Lancer> getLancers() {
        return new ArrayList<>(lancers);
    }

  
    public int getNumeroTour() {
        return numeroTour;
    }

    public int getNombreLancers() {
        return lancers.size();
    }


    public boolean estDernierTour() {
        return estDernierTour;
    }
}
