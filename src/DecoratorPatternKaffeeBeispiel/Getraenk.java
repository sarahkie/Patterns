package DecoratorPatternKaffeeBeispiel;

public abstract class Getraenk {
    public Getraenk(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public String beschreibung;
    public abstract double kostet();
}
