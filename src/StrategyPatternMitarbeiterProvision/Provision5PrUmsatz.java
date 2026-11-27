package StrategyPatternMitarbeiterProvision;

public class Provision5PrUmsatz implements ProvisionsStragegie {
    @Override
    public double provisionsBerechnung(Mitarbeiter m) {
        double provision=m.umsatz*0.05;
        return provision;
    }

    @Override
    public String toString() {
        return "Provision5PrUmsatz{}";
    }
}
