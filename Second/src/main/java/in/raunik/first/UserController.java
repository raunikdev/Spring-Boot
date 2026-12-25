package in.raunik.first;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private Map<Integer, User> userDb = new HashMap<>();

    @PostMapping
    public String createUser(@RequestBody User user){
        System.out.println(user.getEmail());
        userDb.putIfAbsent(user.getId(), user);
        return "user created!";
    }
    @PutMapping()
    public String updateUser(@RequestBody User user){
        if(userDb.containsKey(user.getId())){
            userDb.put(user.getId(),user);
        }
        System.out.println(user.getEmail());
        return "User Updated!";
    }
    @GetMapping
    public List<User> getUsers(){
        return new ArrayList<>(userDb.values());
    }
    @DeleteMapping("/{id}")
    public String Delete(@PathVariable int id){
        userDb.remove(id);
        return "That Id removed";

    }
}
