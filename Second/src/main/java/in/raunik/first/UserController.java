package in.raunik.first;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private Map<Integer, User> userDb = new HashMap<>();

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        System.out.println(user.getEmail());
        userDb.putIfAbsent(user.getId(), user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    @PutMapping()
    public ResponseEntity<String> updateUser(@RequestBody User user){
        if(userDb.containsKey(user.getId())){
            userDb.put(user.getId(),user);
            System.out.println(user.getEmail());
            return new ResponseEntity<>("User Updated",HttpStatus.ACCEPTED);
        }else{
            return new ResponseEntity<>("Not Found",HttpStatus.NOT_FOUND);
        }
//        return "User Updated!";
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
    @GetMapping("/{id}")
    public ResponseEntity<User> getSpecificUser(@PathVariable int id){
        if(!userDb.containsKey(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(userDb.get(id));
    }
    @GetMapping("/search")
    public ResponseEntity<String> searchSpecific(@RequestParam String name){
        System.out.println(name);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Seached Name in Console");
    }
}
