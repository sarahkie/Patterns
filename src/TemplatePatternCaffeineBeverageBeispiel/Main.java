package TemplatePatternCaffeineBeverageBeispiel;
/*
Template Methode Pattern definiert ein Skelett für einen Algorithmus in einer Methode, wobei Schritte
an die Subklassen delegiert werden. Subklassen redefinieren gewissen Schritte ohne die Struktur zu verändern
 */
public class Main {
    public static void main(String[] args) {

        ChaiTea ct = new ChaiTea();
        ct.prepareRecipe();

    }
}