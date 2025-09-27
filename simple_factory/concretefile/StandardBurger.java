package simple_factory.concretefile;

import simple_factory.abstractfile.Burger;

public class StandardBurger extends Burger {
  @Override
  public void prepare() {
    System.out.println("Preparing Standard Burger");
  }
}
