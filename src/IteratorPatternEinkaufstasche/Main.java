package IteratorPatternEinkaufstasche;


public class Main {
    public static void main(String[] args) {
        Einkaufstasche bag = new Einkaufstasche();
        bag.addToEinkaufstasche(new Artikel(1, "Apfelsaft"));
        bag.addToEinkaufstasche(new Artikel(2, "Orangen"));
        bag.addToEinkaufstasche(new Artikel(6, "Joghurt"));

        for (Artikel a : bag) {
           System.out.println(a);
        }

        EinkaufsTaschenIterator iter=new EinkaufsTaschenIterator(bag.artikelCollection);
        iter.next();
        iter.next();
        iter.next();
        iter.next(); //Hier müsste die Exception kommen

    }
}