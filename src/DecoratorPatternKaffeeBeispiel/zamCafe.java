package DecoratorPatternKaffeeBeispiel;

public class zamCafe {
    public static void main(String[] args) {
        Getraenk specialcoffee=new Milch("Milch",new Espresso("Espresso"));
        Getraenk spezialspezialkaffee=new Sirup("Sirup",new Cappucchino("Cappuchino"));
        System.out.println(spezialspezialkaffee.kostet());
        System.out.println(specialcoffee.kostet());

        //ein Kaffee mit schoko, sirup und milch würde so angelegt:
        Getraenk derUltimativeKaffee=new Schokostreusel("Schoko",new Sirup("Sirup",new Milch("Milch",new Cappucchino("Cappo"))));
        System.out.println(derUltimativeKaffee.kostet());


    }
}
