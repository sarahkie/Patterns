package FactoryPatternPizza;

public class GrazPizzaStore extends PizzaStore{

    @Override
    public Pizza createPizza(String zutat) {
        System.out.println("Wir haben eine Grazer Pizza gemacht mit "+zutat);
        return new GrazPizza(zutat);
    }

}
