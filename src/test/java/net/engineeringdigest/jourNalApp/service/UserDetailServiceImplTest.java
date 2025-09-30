package net.engineeringdigest.jourNalApp.service;

import net.engineeringdigest.jourNalApp.Entity.Users;
import net.engineeringdigest.jourNalApp.repositoryu.userRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.mockito.Mockito.when;

public class UserDetailServiceImplTest {
    @InjectMocks
    private UserDetailServiceImpl userDetailService;
    @Mock
    private userRepo userrepo;
    @BeforeEach
    void setup(){
        MockitoAnnotations.initMocks(this);
    }
    @Test
    void loadUserByUsernameTset(){
        when(userrepo.findByUserName(ArgumentMatchers.anyString())).thenReturn(Users.builder().userName("ram").password("wewew").roles(new ArrayList<>()).build());
        UserDetails user = userDetailService.loadUserByUsername("ram");
        Assertions.assertNotNull(user);
    }
}
