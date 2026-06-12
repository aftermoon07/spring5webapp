package guru.springframework.didemo.services;

// Comment these out so Spring completely ignores this file for now!
// @Service
// @Primary
public class PrimaryGreetingService implements GreetingService {

    @Override
    public String sayGreeting() {
        return "Hello - I am the PRIMARY default worker!";
    }
}