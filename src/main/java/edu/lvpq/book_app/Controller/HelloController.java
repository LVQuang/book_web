package edu.lvpq.book_app.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class HelloController {
    @GetMapping("/hello")
    public String getHellWorld() {
        return "Hello World";
    }
}
