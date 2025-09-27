package strategies.walk;
import interfaces.Walkable;

public class NormalWalk implements Walkable {
  @Override
  public void walk() {
      System.out.println("Walking normally...");
  }
  
}
