package com.url_shortner.Service;


import com.url_shortner.Model.Users;
import com.url_shortner.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userrepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user=userrepo.findByUsername(username);

        if(user==null){
            System.out.println("User 404");
            throw new UsernameNotFoundException("User 404");
        }


        return new UserPrinciple(user);
    }
}
