package com.san.auth;

import com.san.entity.User;
import com.san.repo.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@Service
@Component
public class CustomDetailsService implements UserDetailsService {

    @Autowired
    private Userrepository userrepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user =userrepository.findByEmail(email);
        if (user==null){

            System.out.println("user not found"+email);
        throw new UsernameNotFoundException("user not found "+email);
        }

        return new UserPrinciples(user);
    }
}
