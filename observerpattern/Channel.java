package observerpattern;

import java.util.ArrayList;
import java.util.List;

public class Channel implements IChannel {
    private String name;
    private String latestVideo;
    private List<ISubscriber> subscribers = new ArrayList<>();

    public Channel(String name) {
        this.name = name;
    }

    @Override
    public void subscribe(ISubscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println("Subscriber added to " + name);
    }

    @Override
    public void unsubscribe(ISubscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println("Subscriber removed from " + name);
    }

    @Override
    public void notifySubscribers() {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update(latestVideo);
        }
    }

    public void uploadVideo(String title) {
        this.latestVideo = title;
        System.out.println(name + " uploaded a new video: " + title);
        notifySubscribers();
    }
}
