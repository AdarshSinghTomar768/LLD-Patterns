package src.burgers;


public class StandardBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("Preparing Standard Burger...");
    }
}
