package observerpattern;

public class Subscriber implements ISubscriber {
    private String name;
    private Channel channel;

    public Subscriber(String name) {
        this.name = name;
    }

    public void subscribeChannel(Channel channel) {
        this.channel = channel;
        channel.subscribe(this);
    }

    @Override
    public void update(String videoTitle) {
        System.out.println(name + " received notification: New video uploaded -> " + videoTitle);
    }
}
