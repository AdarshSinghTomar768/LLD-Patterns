package src.burgers;

public class PremiumBurger extends Burger {
  @Override
  public void prepare() {
      System.out.println("Preparing Premium Burger...");
  }
}
