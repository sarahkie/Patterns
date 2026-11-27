package ObserverPatternPingu;

public class Main {
    static void main() {
        Pinguin pingu = new Pinguin("Pingu hüpft Springseil");
        Observer forscher1 = new Forscher(pingu);
        Observer forscher2 = new Forscher(pingu);
        Observer forscher3 = new Forscher(pingu);
        pingu.registerObserver(forscher1);
        pingu.registerObserver(forscher2);
        pingu.registerObserver(forscher3);
        pingu.setAktion("Pingu springt Seil");
        pingu.benachrichtigeObserver();

    }
}
