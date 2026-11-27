package TemplatePatternCaffeineBeverageBeispiel;

public abstract class CaffeineBeverage {
    // Template Methode: Diese Methode kann nicht überschrieben werden
    public final void prepareRecipe(){
        // Skelette unseres Algos
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    // Die Methoden die von der Template Methode aufgerufen werden
    // sind je nach Anwendungsfall abstract
    protected void boilWater(){
        System.out.println("Boil water with 100 deg C");
    }
    protected abstract void brew();

    protected void pourInCup(){
        System.out.println("Pour into Cup");
    }

    protected abstract void addCondiments();
}
