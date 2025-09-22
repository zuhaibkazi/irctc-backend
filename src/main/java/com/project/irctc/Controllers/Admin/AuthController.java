package com.project.irctc.Controllers.Admin;

import com.project.irctc.DTO.ErrorResponse;
import com.project.irctc.DTO.JWTResponse;
import com.project.irctc.DTO.LoginRequest;
import com.project.irctc.DTO.UserDTO;
import com.project.irctc.Security.CustomUserDetailsService;
import com.project.irctc.Security.JWTHelper;
import com.project.irctc.Service.Implementations.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);


    private JWTHelper jwtHelper;

    private CustomUserDetailsService userDetailsService;


    private AuthenticationManager authenticationManager;

    private UserService userService;

    public AuthController(JWTHelper jwtHelper, CustomUserDetailsService userDetailsService, AuthenticationManager authenticationManager, UserService userService) {
        this.jwtHelper = jwtHelper;
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest loginRequest
            ){
        //code to generate token
try
        {

            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password());
            authenticationManager.authenticate(authentication);
            logger.info("authentiaction done {} ",authentication);
            UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.username());
            String token = jwtHelper.generateToken(userDetails);
            JWTResponse jwtResponse = new JWTResponse(
                    token,
                    userDetails
            );

            return new ResponseEntity<>(jwtResponse, HttpStatus.OK);

        } catch (BadCredentialsException e) {
    logger.error("error due to ",e.getClass().getName());
    ErrorResponse errorResponse = new ErrorResponse(
            "invalid credentials",
            "403",
            false
    );
    return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
}


    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
          @Valid @RequestBody UserDTO userDTO
            )
    {
     return  new ResponseEntity<>(userService.registerUser(userDTO),HttpStatus.OK);
    }

    @PostMapping("/register-admin")
    public ResponseEntity<?> registerAdmin(
            @Valid @RequestBody UserDTO userDTO
    )
    {
        return  new ResponseEntity<>(userService.registerAdmin(userDTO),HttpStatus.OK);
    }

}
