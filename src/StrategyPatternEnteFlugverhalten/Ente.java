package StrategyPatternEnteFlugverhalten;

public abstract class Ente {
    String name;
    Flugverhalten flu;

    public Ente(String name, Flugverhalten flu) {
        this.name = name;
        this.flu = flu;
    }

    public void quaken() {
    }

    public abstract void anzeigen();

    public void schwimmen() {
    }

    public void performFliegen() {
        if (flu!=null){
        flu.fliegen();}
    }
}
