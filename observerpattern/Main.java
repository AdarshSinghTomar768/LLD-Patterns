package observerpattern;

public class Main {
    public static void main(String[] args) {
        Channel channel = new Channel("TechWithAdarsh");

        Subscriber s1 = new Subscriber("Ayaan");
        Subscriber s2 = new Subscriber("Daksh");
        Subscriber s3 = new Subscriber("Adarsh");

        // Subscribing users to channel
        s1.subscribeChannel(channel);
        s2.subscribeChannel(channel);
        s3.subscribeChannel(channel);

        // Upload video
        channel.uploadVideo("Observer Pattern Explained");

        // Unsubscribe one user
        channel.unsubscribe(s2);

        // Upload another video
        channel.uploadVideo("Factory Pattern in Java");
    }
}
