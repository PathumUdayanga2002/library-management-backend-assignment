package com.library.backend.controller;

 
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

import com.library.backend.model.User;
import com.library.backend.model.Role;
import com.library.backend.repository.UserRepository;
import com.library.backend.repository.RoleRepository;
import com.library.backend.security.jwt.JwtUtils;
import com.library.backend.dto.LoginRequest;
import com.library.backend.dto.SignupRequest;
import com.library.backend.dto.JwtResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public AuthController(AuthenticationManager am, UserRepository ur, RoleRepository rr,
                          PasswordEncoder pe, JwtUtils ju) {
        this.authenticationManager = am;
        this.userRepository = ur;
        this.roleRepository = rr;
        this.encoder = pe;
        this.jwtUtils = ju;
    }

    @PostMapping("/signin")
    public JwtResponse authenticateUser(@RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);
        return new JwtResponse(jwt);
    }

    @PostMapping("/signup")
    public String registerUser(@RequestBody SignupRequest signupRequest) {
        if (userRepository.existsByUsername(signupRequest.getUsername())) {
            return "Error: Username is taken!";
        }

        Role userRole = roleRepository.findByName(signupRequest.getRole())
            .orElseThrow(() -> new RuntimeException("Error: Role " + signupRequest.getRole() + " is not found!"));

        User user = new User();
        user.setUsername(signupRequest.getUsername());
        user.setPassword(encoder.encode(signupRequest.getPassword()));

        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);
        userRepository.save(user);
        return "User Registered!";
    }   
}
