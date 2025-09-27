package simple_factory.factoryClass;

import simple_factory.abstractfile.Burger;
import simple_factory.concretefile.BasicBurger;
import simple_factory.concretefile.PremiumBurger;
import simple_factory.concretefile.StandardBurger;

public class BurgerFactory {

    public static Burger createBurger(String type) {
        switch (type.toLowerCase()) {
            case "basic":
                return new BasicBurger();
            case "standard":
                return new StandardBurger();
            case "premium":
                return new PremiumBurger();
            default:
                throw new IllegalArgumentException("Unknown burger type: " + type);
        }
    }
}
