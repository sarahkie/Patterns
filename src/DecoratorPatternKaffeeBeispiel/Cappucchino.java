package DecoratorPatternKaffeeBeispiel;

public class Cappucchino extends Getraenk{
    public Cappucchino(String beschreibung) {
        super(beschreibung);
    }

    @Override
    public double kostet() {
        return 3.9;
    }
}
