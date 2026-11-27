package StrategyPatternMitarbeiterProvision;

public class Provision10PrGewinn implements ProvisionsStragegie {

    @Override
    public double provisionsBerechnung(Mitarbeiter m) {
        return m.gewinn * 0.1;
    }

    @Override
    public String toString() {
        return "Provision10PrGewinn{}";
    }
}
