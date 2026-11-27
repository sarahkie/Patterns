package DecoratorPatternKaffeeBeispiel;

public class Espresso extends Getraenk {
    public Espresso(String beschreibung) {
        super(beschreibung);
    }

    @Override
    public double kostet() {
        return 3.5;
    }
}
