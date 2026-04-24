package com.pos.axispos.Services;

import com.pos.axispos.Entities.User;
import com.pos.axispos.Repositories.AuthenticateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class JPAUserDetailsService implements UserDetailsService {

    @Autowired
    private AuthenticateRepository authenticateRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<User> userOptional = authenticateRepository.findByEmail(email);
        if (userOptional.isEmpty()) {
            throw new UsernameNotFoundException(String.format("El email %s no pertenece a alguna cuenta", email));
        }
        User user = userOptional.orElseThrow();
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(user.getRol().toString());
        List<SimpleGrantedAuthority> authorities = Collections.singletonList(authority);
        return new org.springframework.security.core.userdetails.User(user.getEmail(),user.getPassword(),user.getActive(),true,true,true,authorities);
    }
}
