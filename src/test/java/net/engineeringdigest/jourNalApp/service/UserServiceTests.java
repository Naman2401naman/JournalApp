package net.engineeringdigest.jourNalApp.service;

import net.engineeringdigest.jourNalApp.Entity.Users;
import net.engineeringdigest.jourNalApp.repositoryu.userRepo;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private userRepo userrepo;
    @Autowired
    private UserService userService;

    @ParameterizedTest
    @ArgumentsSource(UserArgumentprovider.class)
    public void testFindByUserName(Users user){

     assertTrue(userService.savenewUser(user));
    }
    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,10,2",
            "3,3,2"
    })
    public void test(int a,int b,int expected){
        assertEquals(expected,a+b);
    }
}
