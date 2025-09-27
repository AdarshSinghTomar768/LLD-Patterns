package strategies.talk;

import interfaces.Talkable;

public class NoTalk implements Talkable {
  @Override
  public void talk() {
      System.out.println("I don't talk.");
  }
}
