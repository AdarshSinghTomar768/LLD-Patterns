package strategies.fly;

import interfaces.Flyable;

public class NoFly implements Flyable {
  @Override
  public void fly() {
      System.out.println("I don't fly.");
  }
  
}
