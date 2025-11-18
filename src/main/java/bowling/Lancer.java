package bowling;

public class Lancer {
    private final int quillesAbattues;


    public Lancer(int quillesAbattues) {
        if (quillesAbattues < 0 || quillesAbattues > 10) {
            throw new IllegalArgumentException("Le nombre de quilles abattues doit être entre 0 et 10");
        }
        this.quillesAbattues = quillesAbattues;
    }


    public int getQuillesAbattues() {
        return quillesAbattues;
    }


    public boolean estStrike() {
        return quillesAbattues == 10;
    }
}
