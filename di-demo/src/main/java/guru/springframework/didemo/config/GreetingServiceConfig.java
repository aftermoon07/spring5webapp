package guru.springframework.didemo.config;

import guru.springframework.didemo.services.GreetingRepository;
import guru.springframework.didemo.services.GreetingService;
import guru.springframework.didemo.services.GreetingServiceFactory;
import guru.springframework.didemo.services.EnglishGreetingService;
import guru.springframework.didemo.services.GermanGreetingService;
import guru.springframework.didemo.services.SpanishGreetingService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
public class GreetingServiceConfig {

    @Bean
    public GreetingServiceFactory greetingServiceFactory(GreetingRepository greetingRepository) {
        return new GreetingServiceFactory(greetingRepository);
    }

    @Bean
    @Primary
    @Profile({"default", "en"})
    public GreetingService englishGreetingService(GreetingServiceFactory factory) {
        return factory.createGreetingService("en");
    }

    @Bean
    @Profile("de")
    public GreetingService germanGreetingService(GreetingServiceFactory factory) {
        return factory.createGreetingService("de");
    }

    @Bean
    @Profile("es")
    public GreetingService spanishGreetingService(GreetingServiceFactory factory) {
        return factory.createGreetingService("es");
    }
}