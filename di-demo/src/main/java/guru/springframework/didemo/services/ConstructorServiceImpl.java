package guru.springframework.didemo.services;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Primary
@Profile({"default", "en"})
public class ConstructorServiceImpl implements ConstructorService {
    @Override
    public String sayHello() {
        return "Hello Hello - I am the primary constructor service worker!";
    }

}
