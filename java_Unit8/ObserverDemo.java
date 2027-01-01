package Unit8;
/*
Lab 3: Observer Pattern
Question
Implement the Observer pattern for a news subscription system.
Create a NewsAgency (subject) that maintains a list of Observer objects.
Implement NewsChannel (observer) that prints the news when updated.
Demonstrate by registering two channels and setting news.
*/
import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String news);
}

class NewsAgency {
    private List<Observer> channels = new ArrayList<>();
    private String news;

    public void addObserver(Observer observer) {
        channels.add(observer);
    }

    public void removeObserver(Observer observer) {
        channels.remove(observer);
    }

    public void setNews(String news) {
        this.news = news;
        for (Observer observer : channels) {
            observer.update(news);
        }
    }
}

class NewsChannel implements Observer {
    private String name;

    public NewsChannel(String name) {
        this.name = name;
    }

    @Override
    public void update(String news) {
        System.out.println(name + " received: " + news);
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        System.out.println("Suraj Gupta");
        NewsAgency agency = new NewsAgency();
        agency.addObserver(new NewsChannel("BBC"));
        agency.addObserver(new NewsChannel("CNN"));

        agency.setNews("Java 21 is released!");
    }
}