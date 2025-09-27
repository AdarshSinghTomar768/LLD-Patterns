package src.factories;

import src.burgers.*;
import src.garlicbreads.*;

// Concrete Factory 1
public class SinghFactory implements Factory {

    @Override
    public Burger createBurger(String type) {
        switch (type.toLowerCase()) {
            case "basic": return new BasicBurger();
            case "wheat": return new BasicWheatBurger();
            case "standard": return new StandardBurger();
            case "premium": return new PremiumBurger();
            default: throw new IllegalArgumentException("Unknown Burger type: " + type);
        }
    }

    @Override
    public GarlicBread createGarlicBread(String type) {
        switch (type.toLowerCase()) {
            case "basic": return new BasicGarlicBread();
            case "wheat": return new BasicWheatGarlicBread();
            case "standard": return new StandardGarlicBread();
            case "premium": return new PremiumGarlicBread();
            default: throw new IllegalArgumentException("Unknown GarlicBread type: " + type);
        }
    }
}
