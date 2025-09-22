package com.project.irctc.Security;

import com.project.irctc.Entity.User;
import com.project.irctc.Exceptions.ResourceNotFound;
import com.project.irctc.Repos.UserRepo;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsService.class);
   private final BCryptPasswordEncoder passwordEncoder;

   private UserRepo userRepo;


    public CustomUserDetailsService(BCryptPasswordEncoder passwordEncoder, UserRepo userRepo) {
        this.passwordEncoder = passwordEncoder;
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.info("in userdetails");
        User user = userRepo.findByEmail(username).orElseThrow(() -> new ResourceNotFound("username does not exist"));
        CustomUserDetails userDetails = new CustomUserDetails(user);
        return userDetails;
    }
}
