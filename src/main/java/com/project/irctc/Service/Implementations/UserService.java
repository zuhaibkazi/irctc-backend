package com.project.irctc.Service.Implementations;

import com.project.irctc.DTO.UserDTO;
import com.project.irctc.Entity.Roles;
import com.project.irctc.Entity.User;
import com.project.irctc.Exceptions.ResourceNotFound;
import com.project.irctc.Repos.RoleRepo;
import com.project.irctc.Repos.UserRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserDTO registerUser(UserDTO userDTO){
        User user = modelMapper.map(userDTO, User.class);
        Roles role = roleRepo.findByName("ROLE_NORMAL").orElseThrow(() -> new ResourceNotFound("server is not configureable contact admin"));
        user.getRoles().add(role);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser,UserDTO.class);


    }

    public UserDTO registerAdmin(UserDTO userDTO){
        User user = modelMapper.map(userDTO, User.class);
        Roles role = roleRepo.findByName("ROLE_ADMIN").orElseThrow(() -> new ResourceNotFound("server is not configureable contact admin"));
        user.getRoles().add(role);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser,UserDTO.class);


    }




}
