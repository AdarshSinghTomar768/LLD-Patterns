package context;

import interfaces.Flyable;
import interfaces.Talkable;
import interfaces.Walkable;

public class Robot {
    private Talkable t;
    private Walkable w;
    private Flyable f;

    public Robot(Talkable t, Walkable w, Flyable f) {
        this.t = t;
        this.w = w;
        this.f = f;
    }

    public void talk() { 
      t.talk(); 
    }
    public void walk() { 
      w.walk(); 
    }
    public void fly()  { 
      f.fly(); 
    }

    // Fixed projection behavior (same for all robots)
    public void projection() {
        System.out.println("Standard holographic projection activated.");
    }

    // setters → runtime flexibility
    public void setTalkable(Talkable t) { 
      this.t = t; 
    }
    public void setWalkable(Walkable w) { 
      this.w = w; 
    }
    public void setFlyable(Flyable f)   { 
      this.f = f; 
    }
}
