package StrategyPatternEnteFlugverhalten;

import java.util.ArrayList;

public class Main {
    static void main() {

        ArrayList<Ente> entenhausen = new ArrayList<Ente>();

        Gummiente ente1 = new Gummiente("Dagobert", new SegelFlugVerhalten());

        Mandarinente ente2 = new Mandarinente("Daisy", new FlatterFlugVerhalten());

        Eiderente ente3 = new Eiderente("Boris", new FlatterFlugVerhalten());
        entenhausen.add(ente1);
        entenhausen.add(ente2);
        entenhausen.add(ente3);
        for (Ente e:entenhausen){
            e.anzeigen();
            e.performFliegen();
        }
    }
}
