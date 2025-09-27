package strategies.walk;

import interfaces.Walkable;

public class NoWalk implements Walkable {
  @Override
  public void walk() {
      System.out.println("I don't walk.");
  }
  
}
