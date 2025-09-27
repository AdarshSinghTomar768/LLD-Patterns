package factoryfile;

import abstractfile.Burger1;
import abstractfile.BurgerFactory;
import concretefile.BasicBurger;
import concretefile.PremiumBurger;
import concretefile.StandardBurger;

// SinghBurgerFactory.java
public class SinghBurgerFactory extends BurgerFactory {
  @Override
  public Burger1 createBurger(String type) {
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
