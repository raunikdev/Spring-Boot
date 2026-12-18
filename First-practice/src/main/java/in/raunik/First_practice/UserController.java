package in.raunik.First_practice;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {
    @GetMapping("/users")
    public User getUser(){
        User user = new User(1,"raunik","raunik12@gmail.com");
        return user;
    }
}
