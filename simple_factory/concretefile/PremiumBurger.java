package simple_factory.concretefile;

import simple_factory.abstractfile.Burger;

public class PremiumBurger extends Burger {
  @Override
  public void prepare() {
    System.out.println("Preparing Premium Burger");
  }
  
}
