package StrategyPatternEnteFlugverhalten;

public class Eiderente extends Ente {
    public Eiderente(String name, Flugverhalten flu) {
        super(name, flu);
    }

    @Override
    public void quaken() {
        System.out.println("Eiderente quakt.");
    }

    @Override
    public void anzeigen() {
        System.out.println("Ich bin eine Eiderente namens"+name);
    }

    @Override
    public void schwimmen(){
        System.out.println("Eiderente schwimmt.");
    }

}
