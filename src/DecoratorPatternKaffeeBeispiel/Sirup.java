package DecoratorPatternKaffeeBeispiel;

public class Sirup extends ZutatDecorator {

    public Sirup(String beschreibung, Getraenk getraenk) {
        super(beschreibung, getraenk);
    }

    @Override
    public double kostet() {
        double preis = 1.0 + getraenk.kostet();
        return preis;
    }
}
