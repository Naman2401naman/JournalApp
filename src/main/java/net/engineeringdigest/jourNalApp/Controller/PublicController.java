package net.engineeringdigest.jourNalApp.Controller;

import net.engineeringdigest.jourNalApp.Entity.Users;
import net.engineeringdigest.jourNalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired

    public UserService userService;

    @GetMapping("/health-check")
    public String healthCheck(){
        return "ok";
    }
    @PostMapping("/create-user")
    public void createUser(@RequestBody Users user){
        userService.savenewUser(user);
    }

}
