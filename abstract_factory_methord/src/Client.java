package src;
import src.burgers.Burger;
import src.factories.*;
import src.garlicbreads.GarlicBread;

public class Client {
    public static void main(String[] args) {
        // Singh Factory
        Factory singhFactory = new SinghFactory();
        Burger burger1 = singhFactory.createBurger("standard");
        GarlicBread bread1 = singhFactory.createGarlicBread("premium");
        burger1.prepare();
        bread1.prepare();

        // King Factory
        Factory kingFactory = new KingFactory();
        Burger burger2 = kingFactory.createBurger("basic");
        GarlicBread bread2 = kingFactory.createGarlicBread("wheat");
        burger2.prepare();
        bread2.prepare();
    }
}
