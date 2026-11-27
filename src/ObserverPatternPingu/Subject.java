package ObserverPatternPingu;

public interface Subject {
   void registerObserver(Observer o);
   void removeObserver(Observer o);
   void benachrichtigeObserver();
}
