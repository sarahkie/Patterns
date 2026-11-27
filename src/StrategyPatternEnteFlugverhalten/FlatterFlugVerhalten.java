package StrategyPatternEnteFlugverhalten;

public class FlatterFlugVerhalten implements Flugverhalten{
    @Override
    public void fliegen() {
        System.out.println("Flapp Flapp flatter flatt");
    }
}
