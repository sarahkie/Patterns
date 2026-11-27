package StrategyPatternMitarbeiterProvision;

public class Main {
    public static void main(String[] args) {

        MitarbeiterManager mM = new MitarbeiterManager(new Provision5PrUmsatz());
        mM.addMitarbeiterToList(new Mitarbeiter("Herr Klaus", 1000, 100));
        mM.addMitarbeiterToList(new Mitarbeiter("Herr Weber", 1000, 100));
        mM.addMitarbeiterToList(new Mitarbeiter("Herr Breitfuß", 1000, 100));
        mM.ausgabeAllerProvisionen();
        mM.setProvisionsStragegie(new Provision10PrGewinn()); //switche auf die andere Strategie!
        mM.ausgabeAllerProvisionen();
    }
}
