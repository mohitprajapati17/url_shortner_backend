package com.url_shortner.Service;


import com.url_shortner.Model.Users;
import com.url_shortner.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private BCryptPasswordEncoder encode =new BCryptPasswordEncoder(12);
    @Autowired
    public UserRepo userRepo;
    public Users save(Users users) {
        users.setPassword(encode.encode(users.getPassword()));
        return userRepo.save(users);
    }


    public Users findByUsername(String name) {
        return userRepo.findByUsername(name);
    }
}
