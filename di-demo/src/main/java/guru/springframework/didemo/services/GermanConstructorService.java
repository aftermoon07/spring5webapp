package guru.springframework.didemo.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("de")
public class GermanConstructorService implements ConstructorService {

    @Override
    public String sayHello() {
        return "Hallo - Ich bin der deutsche Dienstleister!";
    }
}