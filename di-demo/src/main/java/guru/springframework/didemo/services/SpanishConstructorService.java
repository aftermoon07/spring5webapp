package guru.springframework.didemo.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("es")
public class SpanishConstructorService implements ConstructorService {

    @Override
    public String sayHello() {
        return "Hola - ¡Soy el trabajador de servicio constructor español!";
    }
}