package AdapterBeispielTurkeyAdapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world! This is the Adapter Example.");

        //AUFGABE ADAPTER:
        // 1) Ente testen in Main.
        // 2) Turkey erstellen mit gobble() und flySmall() (fliegt nur 5m)
        // 3) Adapter für Turkey bauen
        // 4) Turkey über den Adapter im Main testen.
        System.out.println("---------native Duck Object---------");
        Duck d1 = new Duck();
        d1.quack();
        d1.fly();

        System.out.println("---------Turkey Adapter---------");
        Duck a1 = new TurkeyAdapter(new Turkey());
        a1.quack();
        a1.fly();
    }
}