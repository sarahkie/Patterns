package ObserverPatternPingu;

public class Forscher implements Observer {
    Pinguin pinguin;

    public Forscher(Pinguin pingu) {
        this.pinguin = pingu;
    }

    @Override
    public void aktualisiere() {
        System.out.println("Der Forscher sieht, was der Pinguin macht: "+ pinguin.getAktion());
    }
}

