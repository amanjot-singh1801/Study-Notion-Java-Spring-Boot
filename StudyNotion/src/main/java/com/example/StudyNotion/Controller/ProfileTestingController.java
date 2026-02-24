package com.example.StudyNotion.Controller;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class ProfileTestingController {

    @Value("${spring.security.user.name}")
    String username;

    @Value("${spring.security.user.password}")
    String password;

    @PostConstruct
    public  void inti(){
        System.out.println("My user is "+ username + " Password is : "+ password);
    }
}
