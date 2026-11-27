package TemplatePatternCaffeineBeverageBeispiel;

// WICHTIG: Die einzelnen Klassen leiten sich von CaffeineBeverage ab
public class IceCoffee extends CaffeineBeverage {

    @Override
    protected void boilWater() {
        System.out.println("Cool water to 5 deg C");
    }

    @Override
    protected void brew() {
        System.out.println("Set coffee into fridge for 24 hours");
    }

    @Override
    protected void addCondiments() {
        System.out.println("A little bit of sugar");
    }
}
