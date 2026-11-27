package SingletonBeispielLogger;

public class Main {
    public static void main(String[] args) {
        // Erster Zugriff: Erstellt die Instanz
        Logger.getInstance().log("Anwendung gestartet.");

        // Irgendein anderer Code im Programm...

        // Zweiter Zugriff: Nutzt exakt dieselbe Instanz
        Logger.getInstance().log("Datenbankverbindung erfolgreich.");
    }
}
