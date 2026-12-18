package in.raunik.First_practice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartingApplication implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception{
        System.out.println("Server has been initialised with CommandLineRunner!");
    }
}
