package strategies.fly;
import interfaces.Flyable;

public class NormalFly implements Flyable {
  @Override
  public void fly() {
      System.out.println("I am flying normally.");
  }
  
}
