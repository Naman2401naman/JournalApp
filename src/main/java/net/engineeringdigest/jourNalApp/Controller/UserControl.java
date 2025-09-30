package net.engineeringdigest.jourNalApp.Controller;

import net.engineeringdigest.jourNalApp.Entity.Users;
import net.engineeringdigest.jourNalApp.repositoryu.userRepo;
import net.engineeringdigest.jourNalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserControl {

    @Autowired
    public UserService userService;
    @Autowired
    public userRepo userRepos;


    @PutMapping
    public ResponseEntity<?> upDateuser(@RequestBody Users user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userNaam = authentication.getName();
        Users userName = userService.findByUserName(userNaam);

            userName.setUserName(user.getUserName());
            userName.setPassword(user.getPassword());
            userService.savenewUser(userName);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserById() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userRepos.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
