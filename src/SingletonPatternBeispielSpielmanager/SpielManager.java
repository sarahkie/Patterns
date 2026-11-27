package SingletonPatternBeispielSpielmanager;

public class SpielManager {
    private static SpielManager spielManagerInstanz;

    private SpielManager(){
        System.out.println("SpielManager-Instanz wurde erstellt.");
    }

    public static SpielManager getInstance(){
        if (spielManagerInstanz==null){
            spielManagerInstanz=new SpielManager();
        }
        return spielManagerInstanz;
    }
}
