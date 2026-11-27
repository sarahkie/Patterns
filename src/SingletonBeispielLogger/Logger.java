package SingletonBeispielLogger;

public class Logger {

    // 1. Eine private, statische Variable, die die einzige Instanz hält
    private static Logger instance;

    // 2. Ein privater Konstruktor verhindert 'new Logger()' von außen
    private Logger() {
        System.out.println("Logger-Instanz erstellt (Das passiert nur einmal!).");
    }

    // 3. Eine öffentliche, statische Methode, um an die Instanz zu kommen
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    // 4. Die Methode zum Protokollieren
    public void log(String nachricht) {
        System.out.println("[LOG] " + nachricht);
    }
}