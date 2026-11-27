package TemplatePatternCaffeineBeverageBeispiel;

public class ChaiTea extends CaffeineBeverage{
    @Override
    protected void brew() {
        System.out.println("First brew with a little bit of water");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Add milk and honey");
    }
}
