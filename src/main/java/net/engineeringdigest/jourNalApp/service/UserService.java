package net.engineeringdigest.jourNalApp.service;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.jourNalApp.Entity.Users;
import net.engineeringdigest.jourNalApp.repositoryu.userRepo;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
@Slf4j

@Service
public class UserService {

    @Autowired

    private userRepo userRepository;
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public boolean savenewUser(Users user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("Iser"));
            userRepository.save(user);
            return true;
        }catch (Exception e){

            log.debug("namna");


            return false;
        }

    }
    public Users saveAdmin(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("User","ADMIN"));
        return userRepository.save(user);
    }
    public void saveuser(Users user){
        userRepository.save(user);
    }


    public Optional<Users> findById(ObjectId id) {
        return userRepository.findById(id);
    }

    public void deleteById(ObjectId id) {
        userRepository.deleteById(id);
    }
    public List<Users> getAll() {
        return userRepository.findAll();
    }
    public Users findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }

    public void deleteByUserName(String name) {

    }
}
