package IteratorPatternEinkaufstasche;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class EinkaufsTaschenIterator implements Iterator<Artikel> {

    private ArrayList<Artikel> tasche;
    int pos;

    public EinkaufsTaschenIterator(ArrayList<Artikel> bag) {
        tasche = bag;
        pos = 0;
    }

    @Override
    public boolean hasNext() {
        // Gibt einfach true oder false zurück - keine Exception hier!
        if (pos < tasche.size()) {
            System.out.println("Es gibt noch einen Artikel!");
            return true;
        }
        return false;
    }

    @Override
    public Artikel next() {
        // Hier wird geprüft und ggf. die Exception geworfen
        if (!hasNext()) {
            throw new NoSuchElementException("Keine weiteren Artikel in der Tasche!");
        }

        Artikel a = tasche.get(pos);
        pos++;
        System.out.println("Einen Artikel weitergesprungen.");
        return a;
    }
}