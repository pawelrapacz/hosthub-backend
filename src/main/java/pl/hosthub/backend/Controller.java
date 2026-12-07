package pl.hosthub.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/")
    public Greeting greeting() {
        return new Greeting(0, "Hello World!");
    }
}
