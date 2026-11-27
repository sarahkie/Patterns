package FactoryPatternPizza;

public abstract class Pizza {
    private String name;

    public Pizza(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "name='" + name + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }
}
