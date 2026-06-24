package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dto.JwtTokenDto;
import com.codewithmosh.store.dto.RegisterUser;
import com.codewithmosh.store.mapper.ProductMapper;
import com.codewithmosh.store.mapper.UserMapper;
import com.codewithmosh.store.repositories.UserRepository;
import com.codewithmosh.store.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/registerUser")
    public ResponseEntity saveUser(@RequestBody RegisterUser UserDto){

        var user=userMapper.toUser(UserDto);
        if(user.getEmail()==null||user.getPassword()==null|| user.getName()==null || user.getRole()==null){
            return ResponseEntity.badRequest().build();
        }
        if(user.getEmail().trim().equals("")||user.getPassword().trim().equals("") || user.getName().trim().equals("") || user.getRole().trim().equals("")){
            return ResponseEntity.badRequest().build();
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<JwtTokenDto> login(@RequestBody RegisterUser UserDto, HttpServletResponse  response) {
//        var user=userMapper.toUser(UserDto);
//        if(user.getEmail()==null||user.getPassword()==null){
//            return ResponseEntity.badRequest().build();
//        }
//        if(user.getEmail().trim().equals("")||user.getPassword().trim().equals("") ){
//            return ResponseEntity.badRequest().build();
//        }
//
//        var tempUser=userRepository.findByEmail(user.getEmail());
//        if(tempUser==null){
//            return ResponseEntity.badRequest().build();
//        }
//
//        if(!passwordEncoder.matches(user.getPassword(),tempUser.getPassword())){
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//        }
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(UserDto.getEmail(), UserDto.getPassword()));
            String jwtToken = jwtService.generateAccessToken(UserDto.getEmail());
            var tokenDto = new JwtTokenDto(jwtToken);
            String refreshToken = jwtService.generateRefreshToken(UserDto.getEmail());
            Cookie jwtCookie = new Cookie("RefreshToken", refreshToken);
            jwtCookie.setHttpOnly(true);
            jwtCookie.setPath("/users/refresh");
            jwtCookie.setMaxAge(604800);
            jwtCookie.setSecure(true);
            response.addCookie(jwtCookie);
            return ResponseEntity.ok(tokenDto);
        }
        catch(BadCredentialsException e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

    }

    @GetMapping("/test")
    public String test() {
        return "OK";
    }

    @GetMapping("/validate")
    public boolean validateToken(@RequestHeader(name="Authorization", required=false) String token){

        if (token == null || !token.startsWith("Bearer ")) {
            return false;
        }

        var authToken=token.replace("Bearer ", "");
        return jwtService.validateToken(authToken);
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtTokenDto> refreshToken(@CookieValue(name="RefreshToken", required=false) String token){
        if(!jwtService.validateToken(token)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        var claims=jwtService.getClaims(token);
        var email=claims.getSubject();
        var accessToken=jwtService.generateAccessToken(email);
        return ResponseEntity.ok(new JwtTokenDto(accessToken));
    }
}
