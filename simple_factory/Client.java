package simple_factory;

import simple_factory.abstractfile.Burger;
import simple_factory.factoryClass.BurgerFactory;

public class Client {
    public static void main(String[] args) {
        Burger basic = BurgerFactory.createBurger("basic");
        basic.prepare();

        Burger standard = BurgerFactory.createBurger("standard");
        standard.prepare();

        Burger premium = BurgerFactory.createBurger("premium");
        premium.prepare();
    }
}
