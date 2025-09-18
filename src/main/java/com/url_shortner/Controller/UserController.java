package com.url_shortner.Controller;



import com.url_shortner.Model.Users;
import com.url_shortner.Service.JwtService;
import com.url_shortner.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;
@RequestMapping("/api/auth")
@RestController
//@CrossOrigin("*")
public class UserController {

    @Autowired
    public JwtService jwtService;

    @Autowired
    public AuthenticationManager authenticationManager;

    @Autowired
    public UserService userService;

    @PostMapping("public/register")
    public Users register(@RequestBody Users users){
        return userService.save(users);

    }

    @PostMapping("public/login")
    public String login(@RequestBody Users users){

        try{
            Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(users.getUsername(),users.getPassword()));
            if(authentication.isAuthenticated()){
                return jwtService.generateToken(users.getUsername());
            }

        }catch (AuthenticationException e) {
            return "Invalid credentials ";
        }
        return "Unauthorized";
    }
}
