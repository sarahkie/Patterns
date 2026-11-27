package StrategyPatternEnteFlugverhalten;

public class Mandarinente extends Ente {
    public Mandarinente(String name, Flugverhalten flu) {
        super(name, flu);
    }

    @Override
    public void quaken(){
        System.out.println("Mandarinente piepst.");
    }

    @Override
    public void anzeigen() {
        System.out.println("Ich bin eine Mandarinente namens"+name);
    }

    @Override
    public void schwimmen(){
        System.out.println("Mandarinente schwimmt.");
    }
}
