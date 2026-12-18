package in.raunik.first;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/hello")
    public String sayHello(){
        return "hello world";
    }
    @GetMapping("/user")
    public User getUser(){
        return new User(1,"raunik","raunikrai@gmail.com");
    }
}
