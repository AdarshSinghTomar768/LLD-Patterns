import abstractfile.Burger1;
import abstractfile.BurgerFactory;
import factoryfile.KingBurgerFactory;
import factoryfile.SinghBurgerFactory;

public class Client {
  public static void main(String[] args) {
      // Singh's Burger Shop
      BurgerFactory singhFactory = new SinghBurgerFactory();
      Burger1 burger1 = singhFactory.createBurger("basic");
      burger1.prepare();

      // King’s Burger Shop (specializes in Wheat Burgers)
      BurgerFactory kingFactory = new KingBurgerFactory();
      Burger1 burger2 = kingFactory.createBurger("premium");
      burger2.prepare();
  }
}
