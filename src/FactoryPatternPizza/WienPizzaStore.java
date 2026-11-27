package FactoryPatternPizza;

public class WienPizzaStore extends PizzaStore {

    @Override
    public Pizza createPizza(String zutat) {
        System.out.println("Wir haben eine Wiener Pizza gemacht mit "+zutat);
        return new WienPizza(zutat);
    }
}
