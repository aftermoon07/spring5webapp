package guru.springframework.didemo.controllers;

import guru.springframework.didemo.services.ConstructorService;
import org.springframework.stereotype.Controller;

@Controller
public class ChallengerController {
    private final ConstructorService constructorService;
    public ChallengerController(ConstructorService constructorService) {
        this.constructorService = constructorService;

    }
public String getHello(){
        return constructorService.sayHello();
}
}
