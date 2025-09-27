import context.Robot;
import strategies.fly.NoFly;
import strategies.fly.NormalFly;
import strategies.talk.NormalTalk;
import strategies.walk.NormalWalk;

public class StrategyPatternDemo {
    public static void main(String[] args) {
        // Initial Robot setup
        Robot robot = new Robot(
            new NormalTalk(),
            new NormalWalk(),
            new NoFly()
        );

        System.out.println("=== Initial Behaviors ===");
        robot.talk();
        robot.walk();
        robot.fly();
        robot.projection();  // same for all

        // Upgrade at runtime
        System.out.println("\n=== Upgrading Fly Module ===");
        robot.setFlyable(new NormalFly());

        robot.fly();
        robot.projection();  // still same
    }
}
