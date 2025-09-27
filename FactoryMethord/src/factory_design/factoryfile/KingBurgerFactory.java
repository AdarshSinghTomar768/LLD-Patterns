package factoryfile;

import abstractfile.Burger1;
import abstractfile.BurgerFactory;
import concretefile.BasicWheatBurger;
import concretefile.PremiumWheatBurger;
import concretefile.StandardWheatBurger;

// KingBurgerFactory.java
public class KingBurgerFactory extends BurgerFactory {
  @Override
  public Burger1 createBurger(String type) {
      switch (type.toLowerCase()) {
          case "basic":
              return new BasicWheatBurger();
          case "standard":
              return new StandardWheatBurger();
          case "premium":
              return new PremiumWheatBurger();
          default:
              throw new IllegalArgumentException("Unknown wheat burger type: " + type);
      }
  }
}

