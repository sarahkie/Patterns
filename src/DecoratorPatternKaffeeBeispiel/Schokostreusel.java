package DecoratorPatternKaffeeBeispiel;

public class Schokostreusel extends ZutatDecorator{

    public Schokostreusel(String beschreibung, Getraenk getraenk) {
        super(beschreibung, getraenk);
    }

    @Override
    public double kostet() {
        return 1.0+getraenk.kostet();
    }
}
