package guru.springframework.didemo.services;

public class EnglishGreetingService implements GreetingService {

    private final GreetingRepository greetingRepository;

    public EnglishGreetingService(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    @Override
    public String sayGreeting() {
        return greetingRepository.getGreeting();
    }
}
