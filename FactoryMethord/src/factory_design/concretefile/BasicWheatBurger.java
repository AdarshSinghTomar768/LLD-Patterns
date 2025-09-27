package concretefile;

import abstractfile.Burger1;

public class BasicWheatBurger extends Burger1 {
  @Override
  public void prepare() {
      System.out.println("Preparing a Basic Wheat Burger");
  }
}