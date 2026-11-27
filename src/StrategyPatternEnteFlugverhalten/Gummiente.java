package StrategyPatternEnteFlugverhalten;

public class Gummiente extends Ente {
    public Gummiente(String name, Flugverhalten flu) {
        super(name, flu);
    }

    @Override
    public void quaken() {
        System.out.println("Gummiente quietscht.");
    }

    @Override
    public void anzeigen() {
        System.out.println("Ich bin eine Gummiente namens"+name);
    }

    @Override
    public void schwimmen(){
        System.out.println("Gummiente schwimmt.");
    }
}
