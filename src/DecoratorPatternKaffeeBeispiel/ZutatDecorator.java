package DecoratorPatternKaffeeBeispiel;

public abstract class ZutatDecorator extends Getraenk {
    Getraenk getraenk; //hat ein Getränk drin!

    public ZutatDecorator(String beschreibung, Getraenk getraenk) {
        super(beschreibung);
        this.getraenk = getraenk;
    }


}
