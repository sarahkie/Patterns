package ObserverPatternPingu;

import java.util.ArrayList;
import java.util.List;

public class Pinguin implements Subject {
    List<Observer> observers = new ArrayList<>();
    private String aktion;

    public String getAktion() {
        return aktion;
    }

    public void setAktion(String aktion) {
        this.aktion = aktion;
        //man könnte auch hier direkt dann die benachrichtige Methode aufrufen, damit immer automatisch...
    }

    public Pinguin(String aktion) {
        this.aktion = aktion;
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void benachrichtigeObserver() {
        for(Observer o:observers){
            o.aktualisiere();
        }
    }

}
