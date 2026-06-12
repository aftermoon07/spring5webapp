package guru.springframework.didemo.services;

public class GermanGreetingService implements GreetingService {

    private final GreetingRepository greetingRepository;

    public GermanGreetingService(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    @Override
    public String sayGreeting() {
        return "Hallo Welt!";
    }
}