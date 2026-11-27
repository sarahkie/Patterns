package FactoryPatternPizza;

public class Main {
    static void main() {
        PizzaStore wienPizzaStore = new WienPizzaStore();
        PizzaStore grazPizzaStore=new GrazPizzaStore();
        wienPizzaStore.createPizza("Salami");
        grazPizzaStore.createPizza("Veggie");

    }
}
