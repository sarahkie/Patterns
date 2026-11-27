package FactoryPatternPizza;

public abstract class PizzaStore {

    //das ist meine Factory! Die abstrakte Klasse definiert eine
    // Schnittstelle bzw. einen gemeinsamen Ablauf (bestellePizza), über den Operationen gesteuert werden.

    public Pizza bestellePizza(String zutat){
        return createPizza(zutat);
    }

    //Die konkrete Objekterzeugung (createPizza) wird an Unterklassen (GrazPizzaStore, WienPizzaStore) delegiert.
    //Jede Unterklasse entscheidet selbst, welche konkrete Instanz (GrazPizza, WienPizza) erzeugt wird.
    public abstract Pizza createPizza(String zutat);
    //die muss immer konkret implementiert werden!
}
