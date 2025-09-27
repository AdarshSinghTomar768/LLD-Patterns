package concretefile;

import abstractfile.Burger1;

public class BasicBurger extends Burger1 {
  @Override
  public void prepare() {
      System.out.println("Preparing a Basic Burger");
  }
}
