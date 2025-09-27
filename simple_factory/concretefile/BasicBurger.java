package simple_factory.concretefile;

import simple_factory.abstractfile.Burger;

public class BasicBurger extends Burger {
  @Override
  public void prepare() {
    System.out.println("Preparing Basic Burger");
  }
}
