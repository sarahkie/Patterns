package FacadeBeispielHeimkino;

//Angabe Facade:
//Implementiere ein kleines Heimkino-System mit dem Facade-Pattern.
// Es besteht aus den Klassen Fernseher, Soundsystem und BluRayPlayer.
// Jede Klasse bietet passende Methoden zum Einschalten;
// das Soundsystem kann außerdem die Lautstärke einstellen,
// und der Blu-ray-Player kann einen Film starten.
//Erstelle zusätzlich die Klasse HeimkinoFassade. Sie soll die
// drei Komponenten entgegennehmen und eine Methode
// filmStarten(String film) anbieten. Diese Methode schaltet alle
// Geräte ein, setzt die Lautstärke auf einen festen Wert und startet
// den angegebenen Film. Schreibe in Main ein kurzes Beispiel, das
// die Fassade verwendet, um einen Film abzuspielen.
public class Main {
    public static void main(String[] args) {
        HeimkinoFassade heimkino = new HeimkinoFassade(
                new Fernseher(),
                new Soundsystem(),
                new BluRayPlayer());

        heimkino.filmStarten("Findet Nemo");
    }
}
