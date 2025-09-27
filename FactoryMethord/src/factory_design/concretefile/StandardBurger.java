package concretefile;

import abstractfile.Burger1;

public class StandardBurger extends Burger1 {
  @Override
  public void prepare() {
      System.out.println("Preparing a Standard Burger");
  }
}
