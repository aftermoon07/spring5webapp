package guru.springframework.didemo.services;

public class SpanishGreetingService implements GreetingService {

    private final GreetingRepository greetingRepository;

    public SpanishGreetingService(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    @Override
    public String sayGreeting() {
        return "Hola Mundo!";
    }
}