package StrategyPatternEnteFlugverhalten;

public class SegelFlugVerhalten implements Flugverhalten{
    @Override
    public void fliegen() {
        System.out.println("Seeeeegel yeeeeei");
    }
}
