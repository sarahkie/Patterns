package IteratorPatternEinkaufstasche;

import java.util.ArrayList;
import java.util.Iterator;

public class Einkaufstasche implements Iterable<Artikel> {

    public ArrayList<Artikel> artikelCollection;

    public Einkaufstasche() {
        this.artikelCollection = new ArrayList<>() {
        };
    }

    public void addToEinkaufstasche(Artikel a) {

        artikelCollection.add((a));
    }

    @Override
    public Iterator<Artikel> iterator() {
        return new EinkaufsTaschenIterator(artikelCollection);
    }
}
