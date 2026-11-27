package SingletonPatternBeispielSpielmanager;

public class Main {
    public static void main(String[] args) {
        SpielManager.getInstance();
        //wenn ich nochmal drauf zugreife, passiert nix:
        SpielManager.getInstance();
    }
}
