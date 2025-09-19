package com.example.springdemosecurity.controller;

import com.example.springdemosecurity.auth.AuthRequest;
import com.example.springdemosecurity.auth.AuthResponse;
import com.example.springdemosecurity.entity.Role;
import com.example.springdemosecurity.entity.User;
import com.example.springdemosecurity.repository.UserRepository;
import com.example.springdemosecurity.util.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Collections;

@Controller
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest){
        Authentication authentication = authenticationManager.authenticate(
                new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()
                )
        );
        // eger generateToken methodu string gebul etseydi onu obyekte cevirib UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        //sonra         String token = jwtTokenProvider.generateToken(userDetails); yazacaqdiq
        String token = jwtTokenProvider.generateToken(authentication);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest authRequest){
        if(userRepository.findByUsername(authRequest.getUsername()).isPresent()){
            return ResponseEntity.badRequest().body("Username is already taken!");
        }
        User user = new User();
        user.setUsername(authRequest.getUsername());
        user.setPassword(passwordEncoder.encode(authRequest.getPassword()));
        user.setRoles(Collections.singleton(Role.USER));
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully!");
    }


    /// //////
    @GetMapping("/public")
    public String getPublicEndpoint() {
        return "Bu, açıq (public) bir endpoint-dir. Token tələb edilmir.";
    }

    @GetMapping("/secured")
    public String getSecuredEndpoint(Authentication authentication) {
        String username = authentication.getName();
        return "Bu, qorunan (secured) bir endpoint-dir. Daxil oldunuz: " + username;
    }

}
