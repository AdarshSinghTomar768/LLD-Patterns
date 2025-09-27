package concretefile;

import abstractfile.Burger1;

public class PremiumWheatBurger extends Burger1 {
  @Override
  public void prepare() {
      System.out.println("Preparing a Premium Wheat Burger");
  }
}
