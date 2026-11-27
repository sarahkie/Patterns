package IteratorPatternEinkaufstasche;


public class Artikel {
    int anzahl;
    String name;

    public Artikel(int anzahl, String name) {
        this.anzahl = anzahl;
        this.name = name;
    }

    public int getAnzahl() {
        return anzahl;
    }

    public void setAnzahl(int anzahl) {
        this.anzahl = anzahl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Artikel{" +
                "anzahl=" + anzahl +
                ", name='" + name + '\'' +
                '}';
    }
}
