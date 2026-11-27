package DecoratorPatternKaffeeBeispiel;

public class Milch extends ZutatDecorator{

    public Milch(String beschreibung, Getraenk getraenk) {
        super(beschreibung, getraenk);
    }


    @Override
    public double kostet() {
        return 1.0+getraenk.kostet();
    }
}
