package AdapterBeispielTurkeyAdapter;

public class TurkeyAdapter extends Duck {
    Turkey t1;

    public TurkeyAdapter(Turkey t1) {
        this.t1 = t1;
    }

    @Override
    public void quack() {
        t1.gobble();
    }

    @Override
    public void fly() {
        t1.fly();
        t1.fly();
    }
}
